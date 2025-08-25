package com.rekahdo.inventory_service.services;

import com.rekahdo.inventory_service.controllers.RestockController;
import com.rekahdo.inventory_service.dtos.request.BargainRequest;
import com.rekahdo.inventory_service.dtos.entities.RestockDto;
import com.rekahdo.inventory_service.dtos.paginations.RestockPageRequestDto;
import com.rekahdo.inventory_service.dtos.request.RestockRequest;
import com.rekahdo.inventory_service.entities.Restock;
import com.rekahdo.inventory_service.enums.BargainStatus;
import com.rekahdo.inventory_service.enums.RestockStatus;
import com.rekahdo.inventory_service.exceptions.classes.RestockNotFoundException;
import com.rekahdo.inventory_service.mappers.RestockMapper;
import com.rekahdo.inventory_service.mappingJV.RestockMJV;
import com.rekahdo.inventory_service.repositories.RestockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
@Transactional
@RequiredArgsConstructor
public class RestockService {

    private final RestockRepository repository;
    private final RestockMapper mapper;
    private final RestockMJV mjv;

    public void addRestock(RestockRequest request) {
        Restock restock = mapper.toEntity(request);
        restock.setRestockCode(UUID.randomUUID().toString());
        restock.setRequestAt(LocalDateTime.now());
        restock.setRestockStatus(RestockStatus.ORDERED.getIndex());
        repository.save(restock);
    }

    public void addRestock(RestockRequest request, RestockStatus status) {
        Restock restock = mapper.toEntity(request);
        restock.setRestockCode(UUID.randomUUID().toString());
        restock.setRequestAt(LocalDateTime.now());
        restock.setRestockStatus(status.getIndex());
        restock.setBargainStatus(BargainStatus.BARGAINING.getIndex());
        repository.save(restock);
    }

    public MappingJacksonValue getRestocks(RestockPageRequestDto dto) {
        Page<Restock> restockPage = repository.findAll(dto.getPageable());

        Page<RestockDto> restockDtoPage = restockPage.map(restock -> {
            RestockDto restockDto = mapper.toDto(restock);
            restockDto.add(linkTo(methodOn(RestockController.class).getRestock(restock.getId())).withSelfRel());
            return restockDto;
        });

        PagedModel<RestockDto> pagedModel = dto.getPagedModel(restockDtoPage, methodOn(RestockController.class).getRestocks(null));
        return mjv.listFilter(pagedModel);
    }

    public MappingJacksonValue getRestock(Long restockId) {
        Restock restock = repository.findById(restockId)
                .orElseThrow(() -> new RestockNotFoundException(restockId));

        RestockDto restockDto = mapper.toDto(restock);
        restockDto.add(linkTo(methodOn(RestockController.class).getRestocks(null)).withRel("inventories"));
        return mjv.selfFilter(restockDto);
    }

    public void deleteRestocks(List<Long> restockIds) {
        repository.deleteAllById(restockIds);
    }

    public void deleteRestock(Long restockId) {
        repository.deleteById(restockId);
    }

    public void bargain(Long restockId, BargainRequest bargainRequest) {
        Restock restock = repository.findById(restockId)
                .orElseThrow(() -> new RestockNotFoundException(restockId));

        if(bargainRequest.getBargainStatus() == null)
            bargainRequest.setBargainStatus(BargainStatus.BARGAINING);

        mapper.updateEntityFromBargainDto(bargainRequest, restock);
        repository.save(restock);
    }

    public void updateRestockStatus(Long restockId, RestockStatus restockStatus) {
        Restock restock = repository.findById(restockId)
                .orElseThrow(() -> new RestockNotFoundException(restockId));

        restock.setRestockStatus(restockStatus.getIndex());
        repository.save(restock);
    }

}
