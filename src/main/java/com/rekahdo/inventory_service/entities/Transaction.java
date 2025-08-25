package com.rekahdo.inventory_service.entities;

import com.rekahdo.inventory_service.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "inventory_transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "branch_id", nullable = false)
    private Long branchId;

    @Column(name = "reference_id")
    private String referenceId;

    @Column(name = "quantity_change", nullable = false)
    private Integer quantityChange;

    @Column(name = "discount", nullable = false)
    private BigDecimal discount;

    @Column(name = "total_charge", nullable = false)
    private BigDecimal totalCharge;

    @Column(name = "transaction_type", nullable = false)
    private Integer transactionType;

    @Column(name = "transaction_time", nullable = false)
    private LocalDateTime transactionTime;

}