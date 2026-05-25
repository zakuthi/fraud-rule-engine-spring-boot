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
public class DuplicateRule implements FraudRule {

    private final TransactionRepository transactionRepository;
    private static final int TIME_WINDOW_MINUTES = 5;

    @Override
    public Optional<FraudRuleResult> evaluate(Transaction transaction) {
        LocalDateTime windowStart = transaction.getTransactionTime()
                .minusMinutes(TIME_WINDOW_MINUTES);

        List<Transaction> duplicates = transactionRepository
                .findDuplicateTransactions(
                        transaction.getCustomerId(),
                        transaction,
                        windowStart,
                        transaction.getTransactionTime()
                );

        if (!duplicates.isEmpty()) {
            return Optional.of(FraudRuleResult.builder()
                    .ruleName(getRuleName())
                    .severity(Severity.HIGH)
                    .description(String.format(
                            "Duplicate transaction detected for customer %s at merchant %s",
                            transaction.getCustomerId(),
                            transaction.getMerchantName()))
                    .build());
        }
        return Optional.empty();
    }

    @Override
    public String getRuleName() {
        return "DUPLICATE_RULE";
    }
}