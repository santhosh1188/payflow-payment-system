package com.payflow.controller;

import com.payflow.dto.ApiResponse;
import com.payflow.dto.CreatePaymentRequest;
import com.payflow.entity.Transaction;
import com.payflow.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;


    @PostMapping
    public ApiResponse<Transaction> createPayment(
            @Valid @RequestBody CreatePaymentRequest request,
            @RequestHeader("Idempotency-Key") String key
    ) {
        return paymentService.createPayment(request, key);
    }

    @PostMapping("/authorize/{txnId}")
    public ApiResponse<Transaction> authorize(@PathVariable String txnId) {
        return paymentService.authorizePayment(txnId);
    }

    @PostMapping("/capture/{txnId}")
    public ApiResponse<Transaction> capture(@PathVariable String txnId) {
        return paymentService.capturePayment(txnId);
    }
}
