package com.rekahdo.inventory_service.dtos.request;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.rekahdo.inventory_service.dtos.entities.EntityDto;
import com.rekahdo.inventory_service.enums.RestockStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class RestockRequest extends EntityRequest{

    @NotNull(message = "productId can not be null")
    private Long productId;

    @NotNull(message = "branchId can not be null")
    private Long branchId;

    @NotNull(message = "supplierId can not be null")
    private Long supplierId;

    @NotNull(message = "quantity can not be null")
    private Integer quantity;

    @NotNull(message = "price can not be null")
    private double price;

    @NotNull(message = "quantity can not be null")
    private double discount;

    @NotNull(message = "deliveryCost can not be null")
    private double deliveryCost;

}