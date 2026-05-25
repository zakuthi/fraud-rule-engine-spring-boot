package org.capitec.fraudruleenginespringboot.engine;

import org.capitec.fraudruleenginespringboot.domain.Severity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class FraudRuleResult {

    private final String ruleName;
    private final Severity severity;
    private final String description;
}