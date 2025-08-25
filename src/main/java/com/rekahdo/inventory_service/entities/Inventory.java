package com.rekahdo.inventory_service.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "inventories")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false, unique = true)
    private Long productId;

    @Column(name = "branch_id", nullable = false)
    private Long branchId;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(precision = 10, scale = 2)
    private BigDecimal profit;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal cost;

    @Column(precision = 5, scale = 2, nullable = false)
    private BigDecimal discount;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal discountPrice;

    @Column(name = "quantity_on_hand", nullable = false)
    private Integer quantityOnHand;

    @Column(name = "quantity_reserved")
    private Integer quantityReserved;

    @Column(name = "restock_level")
    private Integer restockLevel;

}