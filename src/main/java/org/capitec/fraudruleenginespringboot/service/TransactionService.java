package org.capitec.fraudruleenginespringboot.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.capitec.fraudruleenginespringboot.domain.Transaction;
import org.capitec.fraudruleenginespringboot.event.TransactionEvent;
import org.capitec.fraudruleenginespringboot.repository.TransactionRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public Transaction ingestTransaction(Transaction transaction) {
        log.info("Ingesting transaction for customer: {}", transaction.getCustomerId());
        Transaction saved = transactionRepository.save(transaction);
        eventPublisher.publishEvent(new TransactionEvent(this, saved));
        log.info("Transaction saved and event published: {}", saved.getId());
        return saved;
    }

    public List<Transaction> getTransactionsByCustomer(String customerId) {
        return transactionRepository.findByCustomerId(customerId);
    }

    public Transaction getTransactionById(UUID id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found: " + id));
    }
}