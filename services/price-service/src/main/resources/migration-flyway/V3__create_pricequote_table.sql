CREATE TABLE price_quote(
    price_quote_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    purchase_point_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    price numeric (12,2) NOT NULL,
    unit_of_measure VARCHAR(20) NOT NULL,
    valid_from timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT fk_price_quote_purchase_point FOREIGN KEY (purchase_point_id) references purchase_point (purchase_point_id),
    CONSTRAINT fk_price_quote_product FOREIGN KEY (product_id) references product (product_id),
    CONSTRAINT chk_price_quote_price_positive CHECK (price > 0),
    CONSTRAINT chk_price_quote_unit_of_measure CHECK (unit_of_measure IN ('TONNE','DECITONNE', 'KILOGRAM', 'LITRE'))
);