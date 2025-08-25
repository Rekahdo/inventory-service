package com.rekahdo.inventory_service.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "restocks")
public class Restock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String restockCode;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "branch_id", nullable = false)
    private Long branchId;

    @Column(name = "supplier_id", nullable = false)
    private Long supplierId;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "bargain_price", precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(precision = 5, scale = 2, nullable = false)
    private BigDecimal discount;

    @Column(name = "sold_price", precision = 10, scale = 2, nullable = false)
    private BigDecimal discountPrice;

    @Column(name = "delivery_cost", precision = 10, scale = 2, nullable = false)
    private BigDecimal deliveryCost;

    @Column(name = "total_cost", precision = 10, scale = 2, nullable = false)
    private BigDecimal totalCost;

    @Column(name = "restock_status", nullable = false)
    private Integer restockStatus;

    @Column(name = "bargain_status", nullable = false)
    private Integer bargainStatus;

    private LocalDateTime requestAt;

}