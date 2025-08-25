package com.rekahdo.inventory_service.dtos.request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class InventoryRequest extends EntityRequest{

    @NotNull(message = "restockId can not be null")
    private Long restockId;

    @NotNull(message = "profit can not be null")
    private double profit;

    @NotNull(message = "discount can not be null")
    private double discount;

    private Integer restockLevel;

}
