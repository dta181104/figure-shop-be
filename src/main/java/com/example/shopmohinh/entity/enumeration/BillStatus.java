package com.example.shopmohinh.entity.enumeration;

public enum BillStatus {
    WAITING_FOR_PAYMENT(1),
    WAITING_FOR_CONFIRMATION(2),
    CONFIRMED(3),
    DELIVERED(4),
    DELIVERY_SUCCESSFUL(5);

    BillStatus(int value) {
    }

}
