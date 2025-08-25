package com.rekahdo.inventory_service.services;

import com.rekahdo.inventory_service.controllers.InventoryController;
import com.rekahdo.inventory_service.dtos.entities.InventoryDto;
import com.rekahdo.inventory_service.dtos.entities.TransactionDto;
import com.rekahdo.inventory_service.dtos.paginations.InventoryPageRequestDto;
import com.rekahdo.inventory_service.dtos.request.InventoryRequest;
import com.rekahdo.inventory_service.entities.Inventory;
import com.rekahdo.inventory_service.entities.Restock;
import com.rekahdo.inventory_service.enums.RestockStatus;
import com.rekahdo.inventory_service.enums.TransactionType;
import com.rekahdo.inventory_service.exceptions.classes.InventoryNotFoundException;
import com.rekahdo.inventory_service.exceptions.classes.RestockNotFoundException;
import com.rekahdo.inventory_service.mappers.InventoryMapper;
import com.rekahdo.inventory_service.mappingJV.InventoryMJV;
import com.rekahdo.inventory_service.repositories.InventoryRepository;
import com.rekahdo.inventory_service.repositories.RestockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
@Transactional
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository repository;
    private final InventoryMapper mapper;
    private final InventoryMJV mjv;

    private final TransactionService transactionService;
    private final RestockRepository restockRepository;

    public void addInventory(InventoryRequest request) {
        Restock restock = restockRepository.findById(request.getRestockId())
                .orElseThrow(() -> new RestockNotFoundException(request.getRestockId()));

        if(!Objects.equals(restock.getRestockStatus(), RestockStatus.VERIFIED.getIndex()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, RestockStatus.findByIndex(restock.getRestockStatus()).getError());

        TransactionDto transactionDto = new TransactionDto();
        Inventory inventory = new Inventory();
        Optional<Inventory> optional = repository.findByProductId(restock.getProductId());
        if(optional.isEmpty()){
            if(request.getRestockLevel() == null)
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "restockLevel can not be null");

            transactionDto.setTransactionType(TransactionType.SUPPLY);
            inventory.setQuantityOnHand(restock.getQuantity());
            inventory.setQuantityReserved(0);
        } else{
            inventory = optional.get();
            if(request.getRestockLevel() == null)
                request.setRestockLevel(inventory.getRestockLevel());

            transactionDto.setTransactionType(TransactionType.RESTOCK);
            inventory.setQuantityOnHand(restock.getQuantity() + inventory.getQuantityOnHand());
        }

        mapper.updateEntity(request, inventory);
        mapper.updateEntityFromRestock(restock, inventory);
        repository.save(inventory);

        mapper.updateTransactionDtoFromRestock(restock, transactionDto);
        mapper.updateTransactionDtoFromInventory(inventory, transactionDto);
        transactionService.addTransaction(transactionDto);

        restockRepository.deleteById(restock.getId());
    }

    public MappingJacksonValue getInventories(InventoryPageRequestDto dto) {
        Page<Inventory> inventoryPage = repository.findAll(dto.getPageable());

        Page<InventoryDto> inventoryDtoPage = inventoryPage.map(inventory -> {
            InventoryDto inventoryRequest = mapper.toDto(inventory);
            inventoryRequest.add(linkTo(methodOn(InventoryController.class).getInventory(inventory.getId())).withSelfRel());
            return inventoryRequest;
        });

        PagedModel<InventoryDto> pagedModel = dto.getPagedModel(inventoryDtoPage, methodOn(InventoryController.class).getInventories(null));
        return mjv.listFilter(pagedModel);
    }

    public MappingJacksonValue getInventory(Long inventoryId) {
        Inventory inventory = repository.findById(inventoryId)
                .orElseThrow(() -> new InventoryNotFoundException(inventoryId));

        InventoryDto inventoryRequest = mapper.toDto(inventory);
        inventoryRequest.add(linkTo(methodOn(InventoryController.class).getInventories(null)).withRel("inventories"));
        return mjv.selfFilter(inventoryRequest);
    }

    public void deleteInventories(List<Long> inventoryIds) {
        repository.deleteAllById(inventoryIds);
    }

    public void deleteInventory(Long inventoryId) {
        repository.deleteById(inventoryId);
    }
}
