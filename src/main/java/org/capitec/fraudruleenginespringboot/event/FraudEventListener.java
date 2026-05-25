package org.capitec.fraudruleenginespringboot.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.capitec.fraudruleenginespringboot.domain.FraudFlag;
import org.capitec.fraudruleenginespringboot.engine.FraudRuleEngine;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class FraudEventListener {

    private final FraudRuleEngine fraudRuleEngine;

    @Async
    @EventListener
    public void handleTransactionEvent(TransactionEvent event) {
        log.info("Received transaction event for transaction: {}",
                event.getTransaction().getId());

        List<FraudFlag> flags = fraudRuleEngine.evaluate(event.getTransaction());

        if (flags.isEmpty()) {
            log.info("No fraud detected for transaction: {}",
                    event.getTransaction().getId());
        } else {
            log.warn("Fraud detected for transaction: {} — {} flag(s) raised",
                    event.getTransaction().getId(), flags.size());
        }
    }
}