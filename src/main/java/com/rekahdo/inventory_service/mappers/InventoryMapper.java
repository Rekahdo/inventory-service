package com.rekahdo.inventory_service.mappers;

import com.rekahdo.inventory_service.dtos.entities.InventoryDto;
import com.rekahdo.inventory_service.dtos.entities.TransactionDto;
import com.rekahdo.inventory_service.dtos.request.InventoryRequest;
import com.rekahdo.inventory_service.entities.Inventory;
import com.rekahdo.inventory_service.entities.Restock;
import com.rekahdo.inventory_service.entities.Transaction;
import org.mapstruct.*;

import java.math.BigDecimal;
import java.math.MathContext;

@Mapper(componentModel = "spring")
public interface InventoryMapper extends Api_Mapper<Inventory, InventoryRequest, InventoryDto> {

    @Override
    @Mappings({
            @Mapping(target = "price", ignore = true),
            @Mapping(target = "profit", ignore = true),
            @Mapping(target = "cost", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "discountPrice", ignore = true),
    })
    InventoryDto toDto(Inventory Inventory);

    @Override
    @Mappings({
            @Mapping(target = "price", ignore = true),
            @Mapping(target = "profit", ignore = true),
            @Mapping(target = "cost", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "discountPrice", ignore = true),
    })
    Inventory toEntity(InventoryRequest request);

    @Override
    @Mappings({
            @Mapping(target = "price", ignore = true),
            @Mapping(target = "profit", ignore = true),
            @Mapping(target = "cost", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "discountPrice", ignore = true),
    })
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(InventoryRequest source, @MappingTarget Inventory target);

    @Override
    @AfterMapping
    default void afterMappingToDto(@MappingTarget InventoryDto target, Inventory source){
        target.setPrice(source.getPrice().toString());
        target.setProfit(source.getProfit().toString());
        target.setCost(source.getCost().toString());
        target.setDiscount(source.getDiscount().toString());
        target.setDiscountPrice(source.getDiscountPrice().toString());
    }

    @Override
    @AfterMapping
    default void afterMappingToEntity(@MappingTarget Inventory target, InventoryRequest source) {
        target.setProfit(BigDecimal.valueOf(source.getProfit()));
        target.setDiscount(BigDecimal.valueOf(source.getDiscount()));
    }

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "price", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "discountPrice", ignore = true),
    })
    InventoryDto toInventoryDto(Restock restock);

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "price", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "discountPrice", ignore = true),
    })
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromRestock(Restock source, @MappingTarget Inventory target);

    @AfterMapping
    default void afterMappingToDtoFromRestock(@MappingTarget Inventory target, Restock source) {
        BigDecimal quantity = new BigDecimal(source.getQuantity(), MathContext.DECIMAL32);
        BigDecimal cost = source.getTotalCost().divide(quantity, MathContext.DECIMAL32);
        BigDecimal profit = target.getProfit();
        BigDecimal price = cost.add(profit);
        BigDecimal discount = target.getDiscount();
        BigDecimal percentageValue = discount.divide(new BigDecimal(100), MathContext.DECIMAL32).multiply(price);
        BigDecimal discountPrice = price.subtract(percentageValue);

        target.setCost(cost);
        target.setPrice(price);
        target.setDiscountPrice(discountPrice);
    }

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "quantityChange", source = "quantity"),
            @Mapping(target = "totalCharge", source = "totalCost")
    })
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateTransactionDtoFromRestock(Restock source, @MappingTarget TransactionDto target);

    @Mapping(target = "id", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateTransactionDtoFromInventory(Inventory source, @MappingTarget TransactionDto target);

}
