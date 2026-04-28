-- USERS TABLE
CREATE TABLE IF NOT EXISTS users (
                                     id BIGSERIAL PRIMARY KEY,
                                     name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

-- TRANSACTIONS TABLE
CREATE TABLE IF NOT EXISTS transactions (
                                            id BIGSERIAL PRIMARY KEY,
                                            transaction_id VARCHAR(255) UNIQUE NOT NULL,

    merchant_id BIGINT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    currency VARCHAR(10) NOT NULL,

    status VARCHAR(50) NOT NULL,

    card_last4 VARCHAR(4) NOT NULL,

    idempotency_key VARCHAR(255) UNIQUE NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_merchant
    FOREIGN KEY (merchant_id)
    REFERENCES users(id)
    ON DELETE CASCADE
    );

-- INDEXES
CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_txn_id ON transactions(transaction_id);
CREATE INDEX idx_txn_status ON transactions(status);
CREATE INDEX idx_txn_merchant ON transactions(merchant_id);