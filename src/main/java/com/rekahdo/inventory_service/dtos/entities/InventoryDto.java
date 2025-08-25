package com.rekahdo.inventory_service.dtos.entities;

import com.fasterxml.jackson.annotation.JsonFilter;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@JsonFilter("inventoryDtoFilter")
public class InventoryDto extends EntityDto<InventoryDto>{

    private Long id;

    @NotNull(message = "restockId can not be null")
    private Long restockId;

    private Long productId;
    private Long branchId;
    private String price;

    @NotNull(message = "profit can not be null")
    private String profit;

    private String cost;

    @NotNull(message = "discount can not be null")
    private String discount;

    private String discountPrice;
    private Integer quantityOnHand;
    private Integer quantityReserved;
    private Integer restockLevel;

}
