package com.rekahdo.inventory_service.services;

import com.rekahdo.inventory_service.controllers.TransactionController;
import com.rekahdo.inventory_service.dtos.entities.TransactionDto;
import com.rekahdo.inventory_service.dtos.paginations.TransactionPageRequestDto;
import com.rekahdo.inventory_service.dtos.request.TransactionRequest;
import com.rekahdo.inventory_service.entities.Transaction;
import com.rekahdo.inventory_service.exceptions.classes.TransactionNotFoundException;
import com.rekahdo.inventory_service.mappers.TransactionMapper;
import com.rekahdo.inventory_service.mappingJV.TransactionMJV;
import com.rekahdo.inventory_service.repositories.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
@Transactional
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository repository;
    private final TransactionMapper mapper;
    private final TransactionMJV mjv;

    public void addTransaction(TransactionDto dto) {
        Transaction transaction = new Transaction();
        transaction.setTransactionTime(LocalDateTime.now());
        mapper.updateEntityFromDto(dto, transaction);
        repository.save(transaction);
    }

    public MappingJacksonValue getTransactions(TransactionPageRequestDto dto) {
        Page<Transaction> transactionPage = repository.findAll(dto.getPageable());

        Page<TransactionDto> transactionDtoPage = transactionPage.map(transaction -> {
            TransactionDto transactionDto = mapper.toDto(transaction);
            transactionDto.add(linkTo(methodOn(TransactionController.class).getTransaction(transaction.getId())).withSelfRel());
            return transactionDto;
        });

        PagedModel<TransactionDto> pagedModel = dto.getPagedModel(transactionDtoPage, methodOn(TransactionController.class).getTransactions(null));
        return mjv.listFilter(pagedModel);
    }

    public MappingJacksonValue getTransaction(Long transactionId) {
        Transaction transaction = repository.findById(transactionId)
                .orElseThrow(() -> new TransactionNotFoundException(transactionId));

        TransactionDto transactionDto = mapper.toDto(transaction);
        transactionDto.add(linkTo(methodOn(TransactionController.class).getTransactions(null)).withRel("transactions"));
        return mjv.selfFilter(transactionDto);
    }

    public void deleteTransactions(List<Long> transactionIds) {
        repository.deleteAllById(transactionIds);
    }

    public void deleteTransaction(Long transactionId) {
        repository.deleteById(transactionId);
    }
}
