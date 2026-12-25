CREATE TABLE IF NOT EXISTS appliance (
                                         id BIGSERIAL PRIMARY KEY,
                                         name VARCHAR(100) NOT NULL UNIQUE,
    location VARCHAR(100) NOT NULL,
    type VARCHAR(20) NOT NULL CHECK (type IN ('FRIDGE', 'FREEZER')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );
CREATE TABLE IF NOT EXISTS reading (
                                       id BIGSERIAL PRIMARY KEY,
                                       appliance_id BIGINT NOT NULL REFERENCES appliance (id) ON DELETE
    RESTRICT,
    celsius NUMERIC(5,2) NOT NULL CHECK (celsius BETWEEN -40 AND 40),
    taken_at TIMESTAMPTZ NOT NULL,
    source VARCHAR(20) NOT NULL CHECK (source IN ('MANUAL',
                                       'SENSOR'))
    );
CREATE INDEX IF NOT EXISTS ix_reading_appliance_time
    ON reading (appliance_id, taken_at);
CREATE TABLE IF NOT EXISTS alert (
                                     id BIGSERIAL PRIMARY KEY,
                                     appliance_id BIGINT NOT NULL REFERENCES appliance (id) ON
                                                                                                DELETE RESTRICT,
    trigger_reading_id BIGINT NOT NULL UNIQUE REFERENCES reading (id),
    status VARCHAR(10) NOT NULL CHECK (status IN ('OPEN',
                                       'RESOLVED')),
    opened_at TIMESTAMPTZ NOT NULL,
    resolved_at TIMESTAMPTZ,
    corrective_action TEXT,
    CONSTRAINT ck_alert_resolution CHECK (
(status = 'OPEN' AND resolved_at IS NULL AND
 corrective_action IS NULL) OR
(status = 'RESOLVED' AND resolved_at IS NOT NULL AND
 corrective_action IS NOT NULL)
    )
    );
CREATE UNIQUE INDEX IF NOT EXISTS ux_alert_one_open_per_appliance
    ON alert (appliance_id) WHERE status = 'OPEN';