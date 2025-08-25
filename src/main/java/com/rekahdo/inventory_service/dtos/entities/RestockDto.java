package com.rekahdo.inventory_service.dtos.entities;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.rekahdo.inventory_service.enums.BargainStatus;
import com.rekahdo.inventory_service.enums.RestockStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@JsonFilter("restockDtoFilter")
public class RestockDto extends EntityDto<RestockDto>{

    private Long id;

    @NotNull(message = "restockCode can not be null")
    private String restockCode;

    @NotNull(message = "productId can not be null")
    private Long productId;

    @NotNull(message = "branchId can not be null")
    private Long branchId;

    @NotNull(message = "supplierId can not be null")
    private Long supplierId;

    @NotNull(message = "quantity can not be null")
    private Integer quantity;

    @NotNull(message = "price can not be null")
    private String price;

    @NotNull(message = "discount can not be null")
    private String discount;

    @NotNull(message = "discountPrice can not be null")
    private String discountPrice;

    @NotNull(message = "deliveryCost can not be null")
    private String deliveryCost;

    @NotNull(message = "totalCost can not be null")
    private String totalCost;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "restockStatus can not be null")
    private RestockStatus restockStatus;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "bargainStatus can not be null")
    private BargainStatus bargainStatus;

    @NotNull(message = "requestAt can not be null")
    private LocalDateTime requestAt;

}