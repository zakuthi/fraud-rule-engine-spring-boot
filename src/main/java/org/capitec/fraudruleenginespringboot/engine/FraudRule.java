package org.capitec.fraudruleenginespringboot.engine;

import org.capitec.fraudruleenginespringboot.domain.Transaction;

import java.util.Optional;

public interface FraudRule {

    Optional<FraudRuleResult> evaluate(Transaction transaction);

    String getRuleName();
}