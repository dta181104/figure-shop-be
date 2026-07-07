package com.example.shopmohinh.controller;

import com.example.shopmohinh.dto.request.BillCreateRequest;
import com.example.shopmohinh.service.impl.PayMomoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/momo")
@RestController
@RequiredArgsConstructor
public class PayMomoController {
    private final PayMomoService payMomoService;

    @PostMapping
    public String createPayment( @RequestParam("amount") String orderTotal,
                               @RequestParam("orderInfo") String orderInfo,
                               @RequestBody BillCreateRequest request) {
        return payMomoService.createPaymentRequest(orderTotal, orderInfo, request);
    }

    @GetMapping("/order-status")
    public String checkPaymentStatus(@RequestBody String paymentId) {
        return payMomoService.checkPaymentStatus(paymentId);
    }
}
