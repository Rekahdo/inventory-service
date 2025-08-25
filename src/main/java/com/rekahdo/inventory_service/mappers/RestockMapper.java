package com.rekahdo.inventory_service.mappers;

import com.rekahdo.inventory_service.dtos.request.BargainRequest;
import com.rekahdo.inventory_service.dtos.entities.RestockDto;
import com.rekahdo.inventory_service.dtos.request.RestockRequest;
import com.rekahdo.inventory_service.entities.Restock;
import com.rekahdo.inventory_service.enums.BargainStatus;
import com.rekahdo.inventory_service.enums.RestockStatus;
import org.mapstruct.*;

import java.math.BigDecimal;
import java.math.MathContext;

@Mapper(componentModel = "spring")
public interface RestockMapper extends Api_Mapper<Restock, RestockRequest, RestockDto> {

    @Override
    @Mappings({
            @Mapping(target = "price", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "discountPrice", ignore = true),
            @Mapping(target = "deliveryCost", ignore = true),
            @Mapping(target = "totalCost", ignore = true),
            @Mapping(target = "restockStatus", ignore = true),
    })
    RestockDto toDto(Restock Restock);

    @Override
    @Mappings({
            @Mapping(target = "price", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "discountPrice", ignore = true),
            @Mapping(target = "deliveryCost", ignore = true),
            @Mapping(target = "totalCost", ignore = true),
            @Mapping(target = "restockStatus", ignore = true),
    })
    Restock toEntity(RestockRequest request);

    @Override
    @Mappings({
            @Mapping(target = "price", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "discountPrice", ignore = true),
            @Mapping(target = "deliveryCost", ignore = true),
            @Mapping(target = "totalCost", ignore = true),
            @Mapping(target = "restockStatus", ignore = true),
    })
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(RestockRequest source, @MappingTarget Restock target);

    @Override
    @AfterMapping
    default void afterMappingToDto(@MappingTarget RestockDto target, Restock source) {
        target.setPrice(source.getPrice().toString());
        target.setDiscount(source.getDiscount().toString());
        target.setDiscountPrice(source.getDiscountPrice().toString());
        target.setDeliveryCost(source.getDeliveryCost().toString());
        target.setTotalCost(source.getTotalCost().toString());
        target.setRestockStatus(RestockStatus.findByIndex(source.getRestockStatus()));
        target.setBargainStatus(BargainStatus.findByIndex(source.getBargainStatus()));
    }

    @Override
    @AfterMapping
    default void afterMappingToEntity(@MappingTarget Restock target, RestockRequest source) {
        BigDecimal price = BigDecimal.valueOf(source.getPrice());
        BigDecimal discount = BigDecimal.valueOf(source.getDiscount());
        BigDecimal percentageValue = discount.divide(new BigDecimal(100), MathContext.DECIMAL32).multiply(price);
        BigDecimal discountPrice = price.subtract(percentageValue);
        BigDecimal deliveryCost = BigDecimal.valueOf(source.getDeliveryCost());
        BigDecimal quantity = new BigDecimal(source.getQuantity(), MathContext.DECIMAL32);
        BigDecimal totalCost = discountPrice.multiply(quantity).add(deliveryCost);

        target.setPrice(price);
        target.setDiscount(discount);
        target.setDiscountPrice(discountPrice);
        target.setDeliveryCost(deliveryCost);
        target.setTotalCost(totalCost);
    }


    @Mappings({
            @Mapping(target = "price", ignore = true),
            @Mapping(target = "discount", ignore = true),
            @Mapping(target = "deliveryCost", ignore = true),
            @Mapping(target = "bargainStatus", ignore = true),
    })
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromBargainDto(BargainRequest source, @MappingTarget Restock target);

    @AfterMapping
    default void afterMappingToEntityFromBargainDto(@MappingTarget Restock target, BargainRequest source) {
        BigDecimal price = BigDecimal.valueOf(source.getPrice());
        BigDecimal discount = BigDecimal.valueOf(source.getDiscount());
        BigDecimal percentageValue = discount.divide(new BigDecimal(100), MathContext.DECIMAL32).multiply(price);
        BigDecimal discountPrice = price.subtract(percentageValue);
        BigDecimal deliveryCost = BigDecimal.valueOf(source.getDeliveryCost());
        BigDecimal quantity = new BigDecimal(target.getQuantity(), MathContext.DECIMAL32);
        BigDecimal totalCost = discountPrice.multiply(quantity).add(deliveryCost);

        target.setPrice(price);
        target.setDiscount(discount);
        target.setDiscountPrice(discountPrice);
        target.setDeliveryCost(deliveryCost);
        target.setTotalCost(totalCost);
        target.setBargainStatus(source.getBargainStatus().getIndex());
    }

}
