package com.rekahdo.inventory_service.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

@Getter
public enum RestockStatus {

    ORDERED(1, "Order has been sent","Order has not been received. CURRENT STATE: 'ORDERED'. CURRENT STATE: 'ORDERED'"),
    RECEIVED(2, "Order has been received","Order availability has not been confirmed. CURRENT STATE: 'RECEIVED'"),
    AVAILABLE(3, "Order is available","Order has not been authorised to proceed. CURRENT STATE: 'AVAILABLE'"),
    UNAVAILABLE(4, "Order is unavailable","Order is not available at time. CURRENT STATE: 'UNAVAILABLE'"),
    PROCEED(5, "Order has been authorised to proceed","Order has not been processed. CURRENT STATE: 'PROCEED'"),
    PROCESSING(6, "Order is been processed","Order has not completed processing. CURRENT STATE: 'PROCESSING'"),
    PROCESSED(7, "Order has been processed","Order has not been sent out for delivery. CURRENT STATE: 'PROCESSED'"),
    ON_TRANSIT(8, "Order is on it's way","Order has not been delivered. CURRENT STATE: 'ON_TRANSIT'"),
    DELIVERED(9, "Order has been delivered","Order has not began verification. CURRENT STATE: 'DELIVERED'"),
    VERIFYING(10, "Order is been verified","Order has not completed verification. CURRENT STATE: 'VERIFYING'"),
    VERIFIED(11, "Order has been verified","Order has been verified."),
    OUT_OF_STOCK(12, "Order product is currently out of stock","Order product is currently out of stock."),
    NOT_SUFFICIENT(13, "Order quantity is not available in stock","Order quantity is not available in stock."),
    PAUSE(14, "Order has been paused","Order is been paused and can not be processed."),
    RESUME(15, "Order has been resumed","Order has been resumed but waiting to be processed."),
    CANCELLED(16, "Order has been cancelled","Order has not been cancelled.");

    public final Integer index;
    public final String message;
    public final String error;

    RestockStatus(Integer index, String message, String error) {
        this.index = index;
        this.message = message;
        this.error = error;
    }

    public static RestockStatus findByIndex(Integer index){
        Optional<RestockStatus> optional = Arrays.stream(RestockStatus.values())
                .filter(restockStatus -> Objects.equals(restockStatus.getIndex(), index))
                .findFirst();
        return optional.orElse(null);
    }

    public boolean isAfter(RestockStatus restockStatus){
        Integer thisIndex = this.index;
        Integer thatIndex = restockStatus.index;
        return thisIndex > thatIndex;
    }

    public boolean isBefore(RestockStatus restockStatus){
        Integer thisIndex = this.index;
        Integer thatIndex = restockStatus.index;
        return thisIndex < thatIndex;
    }

}
