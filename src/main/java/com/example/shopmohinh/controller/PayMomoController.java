package com.example.shopmohinh.controller;

import com.example.shopmohinh.dto.request.BillCreateRequest;
import com.example.shopmohinh.service.PayMomoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/momo")
@RestController
@RequiredArgsConstructor
public class PayMomoController {
    private final PayMomoService payMomoService;

    @PostMapping
    public String createPayment(@RequestBody BillCreateRequest request) {
        return payMomoService.createPaymentRequest(request);
    }

    @GetMapping("/order-status")
    public String checkPaymentStatus(@RequestParam String orderId) {
        return payMomoService.checkPaymentStatus(orderId);
    }
}
