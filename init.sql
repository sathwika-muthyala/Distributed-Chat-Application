-- Run this as a superuser (e.g., postgres)
CREATE DATABASE distributed_chat;

-- Connect to the distributed_chat database before running the following if not using a script:
-- \c distributed_chat;

CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    display_name VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS chat_messages (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT REFERENCES users(id),
    content TEXT NOT NULL,
    timestamp TIMESTAMP NOT NULL,
    type VARCHAR(50)
);
