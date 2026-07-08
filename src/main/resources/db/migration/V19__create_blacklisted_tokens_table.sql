CREATE TABLE blacklisted_tokens (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    token VARCHAR(512) NOT NULL UNIQUE,

    expiry_date DATETIME NOT NULL,

    created_at DATETIME NOT NULL
);