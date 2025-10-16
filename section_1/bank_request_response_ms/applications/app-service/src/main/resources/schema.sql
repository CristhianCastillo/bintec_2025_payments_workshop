CREATE TABLE IF NOT EXISTS payment_transaction (
   id SERIAL PRIMARY KEY,
    report_percentage INT NOT NULL,
    message VARCHAR(255) NOT NULL,
    credit_payment_id VARCHAR(255),
    debit_payment_id VARCHAR(255),
    value_payment VARCHAR(255) NOT NULL,
    client_origin VARCHAR(255) NOT NULL,
    client_destination VARCHAR(255) NOT NULL,
    key_value_destination VARCHAR(255) NOT NULL,
    result_transaction VARCHAR(255)
);