package org.capitec.fraudruleenginespringboot.repository;

import org.capitec.fraudruleenginespringboot.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    List<Transaction> findByCustomerId(String customerId);

    List<Transaction> findByCustomerIdAndTransactionTimeBetween(
            String customerId,
            LocalDateTime start,
            LocalDateTime end
    );

    @Query("SELECT t FROM Transaction t WHERE t.customerId = :customerId " +
            "AND t.amount = :#{#transaction.amount} " +
            "AND t.merchantName = :#{#transaction.merchantName} " +
            "AND t.transactionTime BETWEEN :start AND :end")
    List<Transaction> findDuplicateTransactions(
            @Param("customerId") String customerId,
            @Param("transaction") Transaction transaction,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}