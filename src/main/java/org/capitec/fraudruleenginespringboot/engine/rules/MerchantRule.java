package org.capitec.fraudruleenginespringboot.engine.rules;

import org.capitec.fraudruleenginespringboot.domain.Severity;
import org.capitec.fraudruleenginespringboot.domain.Transaction;
import org.capitec.fraudruleenginespringboot.engine.FraudRule;
import org.capitec.fraudruleenginespringboot.engine.FraudRuleResult;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;

@Component
public class MerchantRule implements FraudRule {

    private static final Set<String> SUSPICIOUS_CATEGORIES = Set.of(
            "GAMBLING",
            "CRYPTO",
            "ADULT",
            "MONEY_TRANSFER",
            "PAWN_SHOP"
    );

    @Override
    public Optional<FraudRuleResult> evaluate(Transaction transaction) {
        String category = transaction.getMerchantCategory().toUpperCase();

        if (SUSPICIOUS_CATEGORIES.contains(category)) {
            return Optional.of(FraudRuleResult.builder()
                    .ruleName(getRuleName())
                    .severity(Severity.MEDIUM)
                    .description(String.format(
                            "Transaction at suspicious merchant category: %s",
                            transaction.getMerchantCategory()))
                    .build());
        }
        return Optional.empty();
    }

    @Override
    public String getRuleName() {
        return "MERCHANT_RULE";
    }
}