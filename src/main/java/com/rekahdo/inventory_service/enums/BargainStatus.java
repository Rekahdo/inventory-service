package com.rekahdo.inventory_service.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

@Getter
public enum BargainStatus {

    BARGAINING(1, "Order is been bargained"),
    ACCEPTED(2, "Order bargain has been accepted"),
    DENIED(3, "Order bargain has been denied");

    public final Integer index;
    public final String message;

    BargainStatus(Integer index, String message) {
        this.index = index;
        this.message = message;
    }

    public static BargainStatus findByIndex(Integer index){
        Optional<BargainStatus> optional = Arrays.stream(BargainStatus.values())
                .filter(restockStatus -> Objects.equals(restockStatus.getIndex(), index))
                .findFirst();
        return optional.orElse(null);
    }

}
