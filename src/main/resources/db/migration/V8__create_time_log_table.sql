CREATE TABLE time_log (
    id BIGSERIAL PRIMARY KEY,

    work_order_id BIGINT NOT NULL,

    technician_id BIGINT NOT NULL,

    start_time TIMESTAMP WITH TIME ZONE NOT NULL,

    end_time TIMESTAMP WITH TIME ZONE,

    description VARCHAR(500),

    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT fk_time_log_work_order
        FOREIGN KEY (work_order_id)
        REFERENCES work_order(id),

    CONSTRAINT fk_time_log_technician
        FOREIGN KEY (technician_id)
        REFERENCES user_auth(id)
);