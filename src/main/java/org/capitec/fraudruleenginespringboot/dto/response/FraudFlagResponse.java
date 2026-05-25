package org.capitec.fraudruleenginespringboot.dto.response;

import lombok.Builder;
import lombok.Getter;
import org.capitec.fraudruleenginespringboot.domain.Severity;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class FraudFlagResponse {

    private UUID id;
    private UUID transactionId;
    private String ruleName;
    private Severity severity;
    private String description;
    private LocalDateTime flaggedAt;
}