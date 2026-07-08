CREATE TABLE orders (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL,

    total_amount DOUBLE NOT NULL,

    status VARCHAR(30),

    created_at DATETIME,

    CONSTRAINT fk_order_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
);