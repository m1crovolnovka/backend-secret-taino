CREATE TABLE IF NOT EXISTS app_flags (
    flag       VARCHAR(64) PRIMARY KEY,
    applied_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
