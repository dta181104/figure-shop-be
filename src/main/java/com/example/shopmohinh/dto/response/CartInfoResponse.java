package com.example.shopmohinh.dto.response;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.List;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CartInfoResponse {
    String cartCode;

    String username;

    Integer totalProductTypes;

    Integer totalQuantity;

    BigDecimal totalAmount;

    List<CartDetailResponse> items;
}

