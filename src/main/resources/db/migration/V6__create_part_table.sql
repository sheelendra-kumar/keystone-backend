CREATE TABLE part (
    id BIGSERIAL PRIMARY KEY,

    part_name VARCHAR(150) NOT NULL,

    part_number VARCHAR(100) NOT NULL,

    description VARCHAR(500),

    price NUMERIC(12,2) NOT NULL,

    stock_quantity INTEGER NOT NULL,

    active BOOLEAN NOT NULL,

    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT uk_part_number UNIQUE (part_number)
);