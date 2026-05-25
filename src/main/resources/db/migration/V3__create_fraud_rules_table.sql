CREATE TABLE fraud_rules (
                             id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                             rule_name VARCHAR(100) NOT NULL UNIQUE,
                             description TEXT NOT NULL,
                             threshold DECIMAL(19,2),
                             enabled BOOLEAN NOT NULL DEFAULT true,
                             created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO fraud_rules (rule_name, description, threshold, enabled) VALUES
                                                                         ('VELOCITY_RULE', 'Flags customers with 5 or more transactions within 10 minutes', 5, true),
                                                                         ('HIGH_VALUE_RULE', 'Flags transactions above a certain amount threshold', 10000.00, true),
                                                                         ('DUPLICATE_RULE', 'Flags duplicate transactions within 5 minutes', 5, true),
                                                                         ('OFF_HOURS_RULE', 'Flags transactions between midnight and 5am', null, true),
                                                                         ('MERCHANT_RULE', 'Flags transactions from suspicious merchant categories', null, true);
