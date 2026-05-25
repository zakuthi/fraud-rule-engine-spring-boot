package org.capitec.fraudruleenginespringboot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.capitec.fraudruleenginespringboot.domain.Transaction;
import org.capitec.fraudruleenginespringboot.dto.request.TransactionRequest;
import org.capitec.fraudruleenginespringboot.dto.response.TransactionResponse;
import org.capitec.fraudruleenginespringboot.service.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponse> ingestTransaction(
            @Valid @RequestBody TransactionRequest request) {
        Transaction transaction = Transaction.builder()
                .customerId(request.getCustomerId())
                .amount(request.getAmount())
                .currency(request.getCurrency() != null ? request.getCurrency() : "ZAR")
                .merchantName(request.getMerchantName())
                .merchantCategory(request.getMerchantCategory())
                .transactionTime(request.getTransactionTime())
                .build();

        Transaction saved = transactionService.ingestTransaction(transaction);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(toResponse(saved));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<TransactionResponse>> getByCustomer(
            @PathVariable String customerId) {
        List<TransactionResponse> responses = transactionService
                .getTransactionsByCustomer(customerId)
                .stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(toResponse(transactionService.getTransactionById(id)));
    }

    private TransactionResponse toResponse(Transaction transaction) {
        return TransactionResponse.builder()
                .id(transaction.getId())
                .customerId(transaction.getCustomerId())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .merchantName(transaction.getMerchantName())
                .merchantCategory(transaction.getMerchantCategory())
                .transactionTime(transaction.getTransactionTime())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}