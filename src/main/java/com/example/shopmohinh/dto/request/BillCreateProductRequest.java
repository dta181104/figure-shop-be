package com.example.shopmohinh.dto.request;

import lombok.Data;

@Data
public class BillCreateProductRequest {
    private Long productId;
    private Integer quantity;
}

