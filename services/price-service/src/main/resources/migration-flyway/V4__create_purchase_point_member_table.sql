CREATE TABLE purchase_point_member (
    purchase_point_member_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    purchase_point_id BIGINT NOT NULL REFERENCES purchase_point(purchase_point_id),
    user_id UUID NOT NULL,
    CONSTRAINT uq_purchase_point_member UNIQUE (purchase_point_id, user_id)
);