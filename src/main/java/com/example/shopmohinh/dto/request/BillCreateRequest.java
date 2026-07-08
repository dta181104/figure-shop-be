package com.example.shopmohinh.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class BillCreateRequest {
    private Long paymentId;
    private Long customerId;
//    private Float feeShip;
    private String customerName;
    private String phone;
    private String email;
    private String note;
//    private Float totalMoney;
    private String address;
    private List<BillCreateProductRequest> products;
}
