package org.capitec.fraudruleenginespringboot.engine;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.capitec.fraudruleenginespringboot.domain.FraudFlag;
import org.capitec.fraudruleenginespringboot.domain.Transaction;
import org.capitec.fraudruleenginespringboot.repository.FraudFlagRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class FraudRuleEngine {

    private final List<FraudRule> fraudRules;
    private final FraudFlagRepository fraudFlagRepository;

    public List<FraudFlag> evaluate(Transaction transaction) {
        log.debug("Evaluating {} rules for transaction {}",
                fraudRules.size(), transaction.getId());

        List<FraudFlag> flags = fraudRules.stream()
                .map(rule -> rule.evaluate(transaction))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(result -> FraudFlag.builder()
                        .transaction(transaction)
                        .ruleName(result.getRuleName())
                        .severity(result.getSeverity())
                        .description(result.getDescription())
                        .build())
                .toList();

        if (!flags.isEmpty()) {
            fraudFlagRepository.saveAll(flags);
            log.info("Saved {} fraud flags for transaction {}",
                    flags.size(), transaction.getId());
        }

        return flags;
    }
}