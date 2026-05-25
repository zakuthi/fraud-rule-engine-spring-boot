CREATE TABLE transactions (
                              id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                              customer_id VARCHAR(50) NOT NULL,
                              amount DECIMAL(19,2) NOT NULL,
                              currency VARCHAR(3) NOT NULL DEFAULT 'ZAR',
                              merchant_name VARCHAR(100) NOT NULL,
                              merchant_category VARCHAR(50) NOT NULL,
                              transaction_time TIMESTAMP NOT NULL,
                              created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_transactions_customer_id ON transactions(customer_id);
CREATE INDEX idx_transactions_transaction_time ON transactions(transaction_time);