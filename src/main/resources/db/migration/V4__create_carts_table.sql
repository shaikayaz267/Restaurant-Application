CREATE TABLE carts (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT UNIQUE,

    total_price DOUBLE DEFAULT 0,

    CONSTRAINT fk_cart_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
);