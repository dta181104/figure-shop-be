package com.example.shopmohinh.entity.enumeration;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum BillStatus {
    WAITING_FOR_PAYMENT("1"),
    WAITING_FOR_CONFIRMATION("2"),
    CONFIRMED("3"),
    DELIVERING("4"),
    DELIVERY_SUCCESSFUL("5"),
    CANCELED("6");

    private final String value;

    BillStatus(String value) {
        this.value = value;
    }

    public static BillStatus fromValue(String value) {
        return Arrays.stream(values())
                .filter(status -> status.value.equals(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid bill status: " + value));
    }

}
