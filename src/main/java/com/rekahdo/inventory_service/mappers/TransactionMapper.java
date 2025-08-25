package com.rekahdo.inventory_service.mappers;

import com.rekahdo.inventory_service.dtos.entities.TransactionDto;
import com.rekahdo.inventory_service.dtos.request.TransactionRequest;
import com.rekahdo.inventory_service.entities.Inventory;
import com.rekahdo.inventory_service.entities.Restock;
import com.rekahdo.inventory_service.entities.Transaction;
import com.rekahdo.inventory_service.enums.TransactionType;
import org.mapstruct.*;

import java.math.BigDecimal;
import java.math.MathContext;

@Mapper(componentModel = "spring")
public interface TransactionMapper extends Api_Mapper<Transaction, TransactionRequest, TransactionDto> {

    @Override
    @Mappings({
        @Mapping(target = "transactionType", ignore = true),
        @Mapping(target = "discount", ignore = true),
        @Mapping(target = "totalCharge", ignore = true),
    })
    TransactionDto toDto(Transaction transaction);

    @Override
    @Mappings({
            @Mapping(target = "transactionType", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "totalCharge", ignore = true),
    })
    Transaction toEntity(TransactionRequest request);

    @Override
    @Mappings({
            @Mapping(target = "transactionType", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "totalCharge", ignore = true),
    })
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(TransactionRequest source, @MappingTarget Transaction target);

    @Override
    @AfterMapping
    default void afterMappingToDto(@MappingTarget TransactionDto target, Transaction source) {
        target.setTransactionType(TransactionType.findByIndex(source.getTransactionType()));
        target.setDiscount(source.getDiscount().toString());
        target.setTotalCharge(source.getTotalCharge().toString());
    }

    @Override
    @AfterMapping
    default void afterMappingToEntity(@MappingTarget Transaction target, TransactionRequest source) {
        target.setTransactionType(source.getTransactionType().getIndex());
    }

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(TransactionDto source, @MappingTarget Transaction target);

    @AfterMapping
    default void afterMappingToEntityFromDto(@MappingTarget Transaction target, TransactionDto source) {
        target.setTransactionType(source.getTransactionType().getIndex());
    }

}
