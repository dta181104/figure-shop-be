package com.example.shopmohinh.controller;

import com.example.shopmohinh.dto.request.CartDetailRequest;
import com.example.shopmohinh.dto.response.ApiResponse;
import com.example.shopmohinh.dto.response.CartDetailResponse;
import com.example.shopmohinh.dto.response.CartInfoResponse;
import com.example.shopmohinh.service.CartDetailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart-detail")
@Slf4j
@RequiredArgsConstructor
public class CartDetailController {
    private final CartDetailService cartDetailService;

    @PostMapping
    public ApiResponse<CartDetailResponse> addProductToCartDetail(@RequestBody CartDetailRequest request) {
        return ApiResponse.<CartDetailResponse>builder()
                .code(1000)
                .result(cartDetailService.addProductToCartDetail(request))
                .build();
    }

    @GetMapping("/info")
    public ApiResponse<CartInfoResponse> getMyCartInfo() {
        return ApiResponse.<CartInfoResponse>builder()
                .code(1000)
                .result(cartDetailService.getMyCartInfo())
                .build();
    }

    @DeleteMapping
    public ApiResponse<String> deleteProduct(List<Long> productIds) {
        return ApiResponse.<String>builder()
                .code(1000)
                .result(cartDetailService.deleteProduct(productIds))
                .build();
    }
}
