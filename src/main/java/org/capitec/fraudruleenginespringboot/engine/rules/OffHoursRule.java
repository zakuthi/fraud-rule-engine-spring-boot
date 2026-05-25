package org.capitec.fraudruleenginespringboot.engine.rules;

import org.capitec.fraudruleenginespringboot.domain.Severity;
import org.capitec.fraudruleenginespringboot.domain.Transaction;
import org.capitec.fraudruleenginespringboot.engine.FraudRule;
import org.capitec.fraudruleenginespringboot.engine.FraudRuleResult;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.Optional;

@Component
public class OffHoursRule implements FraudRule {

    private static final LocalTime SUSPICIOUS_START = LocalTime.MIDNIGHT;
    private static final LocalTime SUSPICIOUS_END = LocalTime.of(5, 0);

    @Override
    public Optional<FraudRuleResult> evaluate(Transaction transaction) {
        LocalTime transactionTime = transaction.getTransactionTime().toLocalTime();

        if (transactionTime.isAfter(SUSPICIOUS_START) &&
                transactionTime.isBefore(SUSPICIOUS_END)) {
            return Optional.of(FraudRuleResult.builder()
                    .ruleName(getRuleName())
                    .severity(Severity.MEDIUM)
                    .description(String.format(
                            "Transaction at %s is outside normal business hours",
                            transactionTime))
                    .build());
        }
        return Optional.empty();
    }

    @Override
    public String getRuleName() {
        return "OFF_HOURS_RULE";
    }
}