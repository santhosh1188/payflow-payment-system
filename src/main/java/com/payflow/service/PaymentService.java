package com.payflow.service;

import com.payflow.dto.ApiResponse;
import com.payflow.dto.CreatePaymentRequest;
import com.payflow.entity.Transaction;
import com.payflow.entity.TransactionStatus;
import com.payflow.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final TransactionRepository transactionRepository;

    // ✅ Create Payment
    public ApiResponse<Transaction> createPayment(CreatePaymentRequest request, String key) {

        log.info("Creating payment for merchant: {}", request.getMerchantId());

        // Idempotency check
        var existing = transactionRepository.findByIdempotencyKey(key);
        if (existing.isPresent()) {
            log.warn("Duplicate request detected for key: {}", key);
            return new ApiResponse<>(
                    true,
                    "Duplicate request - returning existing transaction",
                    existing.get()
            );
        }

        // Validate card number length
        if (request.getCardNumber().length() < 4) {
            throw new RuntimeException("Invalid card number");
        }

        // Mask card (last 4 digits only)
        String last4 = request.getCardNumber()
                .substring(request.getCardNumber().length() - 4);

        Transaction txn = Transaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .merchantId(request.getMerchantId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .cardLast4(last4)
                .idempotencyKey(key)
                .createdAt(LocalDateTime.now())
                .status(TransactionStatus.CREATED)
                .build();

        transactionRepository.save(txn);

        log.info("Transaction created successfully: {}", txn.getTransactionId());

        return new ApiResponse<>(true, "Payment created", txn);
    }

    // ✅ Authorize Payment
    public ApiResponse<Transaction> authorizePayment(String transactionId) {

        log.info("Authorizing transaction: {}", transactionId);

        Transaction txn = transactionRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (txn.getStatus() != TransactionStatus.CREATED) {
            throw new RuntimeException("Invalid state for authorization");
        }

        txn.setStatus(TransactionStatus.AUTHORIZED);
        transactionRepository.save(txn);

        log.info("Transaction authorized: {}", transactionId);

        return new ApiResponse<>(true, "Payment authorized", txn);
    }

    // ✅ Capture Payment
    public ApiResponse<Transaction> capturePayment(String transactionId) {

        log.info("Capturing transaction: {}", transactionId);

        Transaction txn = transactionRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (txn.getStatus() != TransactionStatus.AUTHORIZED) {
            throw new RuntimeException("Only authorized payments can be captured");
        }

        txn.setStatus(TransactionStatus.CAPTURED);
        transactionRepository.save(txn);

        log.info("Transaction captured: {}", transactionId);

        return new ApiResponse<>(true, "Payment captured", txn);
    }

    // ✅ Reverse Payment
    public ApiResponse<Transaction> reversePayment(String transactionId) {

        log.info("Reversing transaction: {}", transactionId);

        Transaction txn = transactionRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        // Prevent invalid reversal
        if (txn.getStatus() == TransactionStatus.CAPTURED) {
            throw new RuntimeException("Captured payment cannot be reversed directly");
        }

        txn.setStatus(TransactionStatus.REVERSED);
        transactionRepository.save(txn);

        log.info("Transaction reversed: {}", transactionId);

        return new ApiResponse<>(true, "Payment reversed", txn);
    }
}