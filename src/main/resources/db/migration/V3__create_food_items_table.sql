CREATE TABLE food_items (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    food_name VARCHAR(150) NOT NULL,

    description VARCHAR(500),

    price DOUBLE NOT NULL,

    quantity INT NOT NULL,

    created_by BIGINT,

    created_at DATETIME,

    updated_at DATETIME,

    CONSTRAINT fk_food_admin
        FOREIGN KEY (created_by)
        REFERENCES users(id)
);