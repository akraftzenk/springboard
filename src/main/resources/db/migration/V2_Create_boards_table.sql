CREATE TABLE boards (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGSERIAL NOT NULL,
    name varchar(255) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);