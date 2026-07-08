CREATE TABLE coupons (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    code VARCHAR(20) NOT NULL UNIQUE,

    minimum_amount DOUBLE NOT NULL,

    discount_amount DOUBLE NOT NULL,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL,

    updated_at DATETIME NOT NULL
);