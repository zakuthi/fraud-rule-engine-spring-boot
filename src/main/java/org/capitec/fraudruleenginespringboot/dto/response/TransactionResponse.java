package org.capitec.fraudruleenginespringboot.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class TransactionResponse {

    private UUID id;
    private String customerId;
    private BigDecimal amount;
    private String currency;
    private String merchantName;
    private String merchantCategory;
    private LocalDateTime transactionTime;
    private LocalDateTime createdAt;
}