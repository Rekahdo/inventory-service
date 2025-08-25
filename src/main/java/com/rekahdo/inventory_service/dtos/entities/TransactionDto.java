package com.rekahdo.inventory_service.dtos.entities;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.rekahdo.inventory_service.enums.TransactionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@JsonFilter("transactionDtoFilter")
public class TransactionDto extends EntityDto<TransactionDto>{

    private Long id;

    @NotNull(message = "productId can not be null")
    private Long productId;

    @NotNull(message = "branchId can not be null")
    private Long branchId;

    private String referenceId;

    @NotNull(message = "quantityChange can not be null")
    private Integer quantityChange;

    @NotNull(message = "discount can not be null")
    private String discount;

    @NotNull(message = "totalCharge can not be null")
    private String totalCharge;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "transactionType can not be null")
    private TransactionType transactionType;

    private LocalDateTime transactionTime;

}
