CREATE TABLE technician (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150),
    email VARCHAR(255),
    phone VARCHAR(20),
    specialization VARCHAR(150),
    emp_code VARCHAR(100),
    available VARCHAR(50),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    city VARCHAR(100),
    state VARCHAR(100),
    zip_code VARCHAR(20),
    create_at TIMESTAMP
);