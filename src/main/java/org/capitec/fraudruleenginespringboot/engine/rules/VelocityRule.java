package org.capitec.fraudruleenginespringboot.engine.rules;

import lombok.RequiredArgsConstructor;
import org.capitec.fraudruleenginespringboot.domain.Severity;
import org.capitec.fraudruleenginespringboot.domain.Transaction;
import org.capitec.fraudruleenginespringboot.engine.FraudRule;
import org.capitec.fraudruleenginespringboot.engine.FraudRuleResult;
import org.capitec.fraudruleenginespringboot.repository.TransactionRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class VelocityRule implements FraudRule {

    private final TransactionRepository transactionRepository;
    private static final int TRANSACTION_LIMIT = 5;
    private static final int TIME_WINDOW_MINUTES = 10;

    @Override
    public Optional<FraudRuleResult> evaluate(Transaction transaction) {
        LocalDateTime windowStart = transaction.getTransactionTime()
                .minusMinutes(TIME_WINDOW_MINUTES);

        List<Transaction> recentTransactions = transactionRepository
                .findByCustomerIdAndTransactionTimeBetween(
                        transaction.getCustomerId(),
                        windowStart,
                        transaction.getTransactionTime()
                );

        if (recentTransactions.size() >= TRANSACTION_LIMIT) {
            return Optional.of(FraudRuleResult.builder()
                    .ruleName(getRuleName())
                    .severity(Severity.HIGH)
                    .description(String.format(
                            "Customer %s made %d transactions in %d minutes",
                            transaction.getCustomerId(),
                            recentTransactions.size(),
                            TIME_WINDOW_MINUTES))
                    .build());
        }
        return Optional.empty();
    }

    @Override
    public String getRuleName() {
        return "VELOCITY_RULE";
    }
}