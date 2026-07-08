CREATE TABLE cart_items (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    cart_id BIGINT NOT NULL,

    food_item_id BIGINT NOT NULL,

    quantity INT NOT NULL,

    price DOUBLE NOT NULL,

    CONSTRAINT fk_cart_item_cart
        FOREIGN KEY (cart_id)
        REFERENCES carts(id),

    CONSTRAINT fk_cart_item_food
        FOREIGN KEY (food_item_id)
        REFERENCES food_items(id)
);