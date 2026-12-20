CREATE TABLE IF NOT EXISTS card (
                                    card_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
                                    email      VARCHAR(100) NOT NULL,
    amount     INT NOT NULL,
    created_at TIMESTAMP NOT NULL,
    created_by VARCHAR(50) NOT NULL,
    updated_at TIMESTAMP,
    updated_by VARCHAR(50)
    );