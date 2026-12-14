CREATE TABLE product (
    product_id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_name       VARCHAR(255) NOT NULL,
    CONSTRAINT uq_product_name UNIQUE (product_name)
);
