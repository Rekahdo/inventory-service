package com.rekahdo.inventory_service.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

@Getter
public enum TransactionType {

    SUPPLY(1),
    RESTOCK(2),
    SALE(3),
    DAMAGE(4),
    RETURN(5);

    public final Integer index;

    TransactionType(Integer index) {
        this.index = index;
    }

    public static TransactionType findByIndex(Integer index){
        Optional<TransactionType> optional = Arrays.stream(TransactionType.values())
                .filter(transactionType -> Objects.equals(transactionType.getIndex(), index))
                .findFirst();
        return optional.orElse(null);
    }

}
