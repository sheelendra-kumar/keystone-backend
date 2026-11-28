CREATE TABLE work_order (
    id BIGSERIAL PRIMARY KEY,

    title VARCHAR(200) NOT NULL,

    description VARCHAR(1000),

    status VARCHAR(30) NOT NULL,

    priority VARCHAR(20) NOT NULL,

    site_id BIGINT NOT NULL,

    assigned_technician_id BIGINT,

    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT fk_work_order_site
        FOREIGN KEY (site_id)
        REFERENCES site(id),

    CONSTRAINT fk_work_order_technician
        FOREIGN KEY (assigned_technician_id)
        REFERENCES user_auth(id)
);

CREATE INDEX idx_work_order_site_id  ON work_order(site_id);

CREATE INDEX idx_work_order_assigned_technician_id  ON work_order(assigned_technician_id);

CREATE INDEX idx_work_order_status   ON work_order(status);