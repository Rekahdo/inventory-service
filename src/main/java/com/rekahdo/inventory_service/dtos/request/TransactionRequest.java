package com.rekahdo.inventory_service.dtos.request;

import com.rekahdo.inventory_service.enums.TransactionType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class TransactionRequest extends EntityRequest {

    @NotNull(message = "productId can not be null")
    private Long productId;

    @NotNull(message = "branchId can not be null")
    private Long branchId;

    @NotNull(message = "quantityChange can not be null")
    private Integer quantityChange;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "transactionType can not be null")
    private TransactionType transactionType;

}
