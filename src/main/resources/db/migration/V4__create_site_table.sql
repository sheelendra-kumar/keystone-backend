CREATE TABLE site (
    id BIGSERIAL PRIMARY KEY,

    site_name VARCHAR(150) NOT NULL,

    address VARCHAR(255),

    city VARCHAR(100),

    state VARCHAR(100),

    postal_code VARCHAR(20),

    country VARCHAR(100),

    phone VARCHAR(20),

    customer_id BIGINT NOT NULL,

    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT fk_site_customer
        FOREIGN KEY (customer_id)
        REFERENCES customer(id)
);