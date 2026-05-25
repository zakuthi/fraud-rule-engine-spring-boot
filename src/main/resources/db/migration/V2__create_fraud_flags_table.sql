CREATE TABLE fraud_flags (
                             id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                             transaction_id UUID NOT NULL REFERENCES transactions(id),
                             rule_name VARCHAR(100) NOT NULL,
                             severity VARCHAR(20) NOT NULL,
                             description TEXT NOT NULL,
                             flagged_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_fraud_flags_transaction_id ON fraud_flags(transaction_id);