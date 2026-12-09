CREATE TABLE purchase_point (
    purchase_point_id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name       VARCHAR(255) NOT NULL,
    city       VARCHAR(255) NOT NULL,
    address    VARCHAR(255),
    postal_code VARCHAR(6),
    voivodeship VARCHAR(50)  NOT NULL,
    county      VARCHAR(100),
    latitude    NUMERIC(9,6),
    longitude   NUMERIC(9,6),
    nip         VARCHAR(10),
    regon       VARCHAR(14),
    phone_number VARCHAR(16),
    email       VARCHAR(254),
    website     VARCHAR(255),
    active      BOOLEAN      NOT NULL DEFAULT true,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT now(),

    CONSTRAINT chk_purchase_point_postal_code  CHECK (postal_code  ~ '^\d{2}-\d{3}$'),
    CONSTRAINT chk_purchase_point_nip          CHECK (nip          ~ '^\d{10}$'),
    CONSTRAINT chk_purchase_point_regon        CHECK (regon        ~ '^(\d{9}|\d{14})$'),
    CONSTRAINT chk_purchase_point_phone_number CHECK (phone_number ~ '^\+[1-9]\d{6,14}$'),
    CONSTRAINT chk_purchase_point_latitude CHECK (latitude  BETWEEN -90  AND 90),
    CONSTRAINT chk_purchase_point_longitude CHECK (longitude BETWEEN -180 AND 180),
    CONSTRAINT chk_purchase_point_coordinates_pair
        CHECK ((latitude IS NULL) = (longitude IS NULL))
);

CREATE INDEX idx_purchase_point_voivodeship ON purchase_point (voivodeship) WHERE active;

CREATE UNIQUE INDEX uq_purchase_point_local_regon ON purchase_point (regon) WHERE length(regon) = 14;
