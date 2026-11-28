CREATE TABLE part_usage (
    id BIGSERIAL PRIMARY KEY,

    part_id BIGINT NOT NULL,

    work_order_id BIGINT NOT NULL,

    quantity INTEGER NOT NULL,

    used_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT fk_part_usage_part
        FOREIGN KEY (part_id) REFERENCES part(id),

    CONSTRAINT fk_part_usage_work_order
        FOREIGN KEY (work_order_id) REFERENCES work_order(id),

    CONSTRAINT chk_part_usage_quantity
        CHECK (quantity > 0)
);