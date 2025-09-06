CREATE TABLE IF NOT EXISTS CUSTOMERS
(
    id           SERIAL PRIMARY KEY,
    name         VARCHAR(255) NOT NULL,
    surname      VARCHAR(255) NOT NULL,
    age          INT CHECK (age >= 0 AND age <= 150),
    phone_number VARCHAR(20) UNIQUE
);

CREATE TABLE IF NOT EXISTS ORDERS
(
    id           SERIAL PRIMARY KEY,
    date         DATE           NOT NULL DEFAULT CURRENT_DATE,
    customer_id  INT            NOT NULL,
    product_name VARCHAR(255)   NOT NULL,
    amount       DECIMAL(10, 2) NOT NULL CHECK (amount > 0),
    FOREIGN KEY (customer_id) REFERENCES CUSTOMERS (id)
);