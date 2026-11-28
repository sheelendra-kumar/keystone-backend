CREATE TABLE logout_token (
    id BIGSERIAL PRIMARY KEY,
    token TEXT NOT NULL UNIQUE,
    expires_at TIMESTAMP WITH TIME ZONE NOT NULL,
    logged_out_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_logout_token
ON logout_token(token);