package com.rekahdo.inventory_service.dtos.request;

import com.rekahdo.inventory_service.enums.BargainStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class BargainRequest extends EntityRequest {

    @NotNull(message = "price can not be null")
    private double price;

    @NotNull(message = "discount can not be null")
    private double discount;

    @NotNull(message = "deliveryCost can not be null")
    private double deliveryCost;

    private BargainStatus bargainStatus;

}