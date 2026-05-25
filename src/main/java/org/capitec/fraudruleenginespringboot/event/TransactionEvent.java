package org.capitec.fraudruleenginespringboot.event;

import org.capitec.fraudruleenginespringboot.domain.Transaction;
import org.springframework.context.ApplicationEvent;

public class TransactionEvent extends ApplicationEvent {

    private final Transaction transaction;

    public TransactionEvent(Object source, Transaction transaction) {
        super(source);
        this.transaction = transaction;
    }

    public Transaction getTransaction() {
        return transaction;
    }
}