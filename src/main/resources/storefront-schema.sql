CREATE TABLE IF NOT EXISTS products (
    id           INT PRIMARY KEY,
    name         VARCHAR(100)   NOT NULL,
    description  VARCHAR(300)   NOT NULL,
    price        DECIMAL(10, 2) NOT NULL
);

CREATE TABLE IF NOT EXISTS orders (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    customer    VARCHAR(100)   NOT NULL,
    subtotal    DECIMAL(10, 2) NOT NULL,
    created_at  TIMESTAMP      DEFAULT CURRENT_TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS order_items (
    order_id    INT            NOT NULL REFERENCES orders (id),
    product_id  INT            NOT NULL REFERENCES products (id),
    quantity    INT            NOT NULL,
    unit_price  DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (order_id, product_id)
);

MERGE INTO products (id, name, description, price) KEY (id) VALUES
    (1, 'Notebook', 'A5 notebook, 200 ruled pages', 8.50),
    (2, 'Fountain pen', 'Steel nib with blue ink', 32.00),
    (3, 'Desk lamp', 'LED lamp with three brightness levels', 45.90),
    (4, 'Backpack', 'Water resistant, fits a 15 inch laptop', 79.00);
