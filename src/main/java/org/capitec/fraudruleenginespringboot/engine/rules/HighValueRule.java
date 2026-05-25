package org.capitec.fraudruleenginespringboot.engine.rules;

import lombok.RequiredArgsConstructor;
import org.capitec.fraudruleenginespringboot.domain.Severity;
import org.capitec.fraudruleenginespringboot.domain.Transaction;
import org.capitec.fraudruleenginespringboot.engine.FraudRule;
import org.capitec.fraudruleenginespringboot.engine.FraudRuleResult;
import org.capitec.fraudruleenginespringboot.repository.FraudRuleRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class HighValueRule implements FraudRule {

    private final FraudRuleRepository fraudRuleRepository;
    private static final BigDecimal DEFAULT_THRESHOLD = new BigDecimal("10000.00");

    @Override
    public Optional<FraudRuleResult> evaluate(Transaction transaction) {
        BigDecimal threshold = fraudRuleRepository
                .findByRuleName(getRuleName())
                .map(rule -> rule.getThreshold() != null ? rule.getThreshold() : DEFAULT_THRESHOLD)
                .orElse(DEFAULT_THRESHOLD);

        if (transaction.getAmount().compareTo(threshold) > 0) {
            return Optional.of(FraudRuleResult.builder()
                    .ruleName(getRuleName())
                    .severity(Severity.CRITICAL)
                    .description(String.format(
                            "Transaction amount R%.2f exceeds threshold R%.2f",
                            transaction.getAmount(),
                            threshold))
                    .build());
        }
        return Optional.empty();
    }

    @Override
    public String getRuleName() {
        return "HIGH_VALUE_RULE";
    }
}