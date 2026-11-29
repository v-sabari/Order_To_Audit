CREATE TABLE stock_movement (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    item_id       BIGINT        NOT NULL REFERENCES item (id),
    movement_date DATE          NOT NULL DEFAULT CURRENT_DATE,
    qty_in        NUMERIC(18,3) NOT NULL DEFAULT 0,
    qty_out       NUMERIC(18,3) NOT NULL DEFAULT 0,
    unit_cost     NUMERIC(18,4) CHECK (unit_cost >= 0),
    source_type   VARCHAR(30)   NOT NULL,
    source_id     BIGINT,
    created_at    TIMESTAMP     NOT NULL DEFAULT now(),
    created_by    VARCHAR(100)  NOT NULL DEFAULT 'system',
    CONSTRAINT chk_stock_movement_source_type CHECK (source_type IN (
        'OPENING', 'PURCHASE', 'PRODUCTION_ISSUE', 'PRODUCTION_OUTPUT',
        'PRODUCTION_WASTAGE', 'DISPATCH', 'SALES_RETURN', 'ADJUSTMENT')),
    CONSTRAINT chk_stock_movement_non_negative CHECK (qty_in >= 0 AND qty_out >= 0),
    CONSTRAINT chk_stock_movement_one_side CHECK (
        (qty_in > 0 AND qty_out = 0) OR (qty_in = 0 AND qty_out > 0))
);

CREATE INDEX idx_stock_movement_item_date ON stock_movement (item_id, movement_date);

CREATE FUNCTION stock_movement_block_change() RETURNS trigger AS $$
BEGIN
    RAISE EXCEPTION 'stock_movement is append-only: post a reversing row instead';
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_stock_movement_append_only
    BEFORE UPDATE OR DELETE ON stock_movement
    FOR EACH ROW EXECUTE FUNCTION stock_movement_block_change();