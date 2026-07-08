package com.example.shopmohinh.dto.response;

import lombok.Data;

@Data
public class BillDetailResponse {
    private String code;
    private Integer quantity;
    private Float price;
    private String status;
    private ProductResponse product;
}
