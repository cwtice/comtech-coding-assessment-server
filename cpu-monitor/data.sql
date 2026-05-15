CREATE TABLE device_metrics (
    id SERIAL PRIMARY KEY,
    timestamp TIMESTAMPTZ NOT NULL,
    device_id VARCHAR(50) NOT NULL,
    cpu_usage NUMERIC(5,2) NOT NULL,
    status VARCHAR(20) NOT NULL
);

-- Insert the requested test data
INSERT INTO device_metrics (timestamp, device_id, cpu_usage, status) VALUES
('2026-05-15T10:00:00Z', 'alpha', 42.0, 'Online'),
('2026-05-15T10:01:00Z', 'alpha', 45.0, 'Online'),
('2026-05-15T10:02:00Z', 'alpha', 81.0, 'Warning'),
('2026-05-15T10:03:00Z', 'alpha', 91.0, 'Warning'),
('2026-05-15T10:00:00Z', 'beta', 33.0, 'Online'),
('2026-05-15T10:01:00Z', 'beta', 38.0, 'Online'),
('2026-05-15T10:02:00Z', 'beta', 41.0, 'Online'),
('2026-05-15T10:03:00Z', 'beta', 66.0, 'Warning');
