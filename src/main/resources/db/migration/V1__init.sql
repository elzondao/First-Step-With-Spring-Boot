CREATE TABLE IF NOT EXISTS app_health_check (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    note VARCHAR(100) NOT NULL
);

INSERT INTO app_health_check (note)
SELECT 'PostgreSQL migration initialized'
WHERE NOT EXISTS (SELECT 1 FROM app_health_check);

