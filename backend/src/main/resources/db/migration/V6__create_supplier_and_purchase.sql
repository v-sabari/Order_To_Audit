CREATE TABLE supplier (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    gstin      VARCHAR(15),
    phone      VARCHAR(20),
    active     BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE TABLE purchase (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    supplier_id   BIGINT       NOT NULL REFERENCES supplier (id),
    invoice_no    VARCHAR(50)  NOT NULL,
    purchase_date DATE         NOT NULL,
    created_by    VARCHAR(100) NOT NULL DEFAULT 'system',
    created_at    TIMESTAMP    NOT NULL DEFAULT now(),
    CONSTRAINT uq_purchase_supplier_invoice UNIQUE (supplier_id, invoice_no)
);

CREATE TABLE purchase_line (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    purchase_id BIGINT        NOT NULL REFERENCES purchase (id),
    item_id     BIGINT        NOT NULL REFERENCES item (id),
    quantity    NUMERIC(18,3) NOT NULL CHECK (quantity > 0),
    unit_cost   NUMERIC(18,4) NOT NULL CHECK (unit_cost >= 0)
);