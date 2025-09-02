CREATE TABLE product
(
    id           INT AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    description  VARCHAR(1000) NOT NULL,
    amount       INT NOT NULL,
    price         DECIMAL(10,2) NOT NULL
);

CREATE TABLE order
(
    id     INT AUTO_INCREMENT PRIMARY KEY,
    paid   BIT NOT NULL
);

CREATE TABLE order_product
(
    id          INT AUTO_INCREMENT PRIMARY KEY,
    order_id    INT NOT NULL,
    product_id  INT NOT NULL,
    amount      INT NOT NULL,
    FOREIGN KEY(order_id) REFERENCES order (id),
    FOREIGN KEY(product_id) REFERENCES product (id),
    UNIQUE (order_id, product_id)
);