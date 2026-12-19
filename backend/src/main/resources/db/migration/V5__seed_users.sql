CREATE EXTENSION IF NOT EXISTS pgcrypto;

INSERT INTO app_user (username, password_hash, full_name, role) VALUES
    ('salesman1',   crypt('salesman123',   gen_salt('bf', 10)), 'Salesman One',   'SALESMAN'),
    ('admin1',      crypt('admin123',      gen_salt('bf', 10)), 'Admin One',      'ADMIN'),
    ('production1', crypt('production123', gen_salt('bf', 10)), 'Production One', 'PRODUCTION'),
    ('accountant1', crypt('accountant123', gen_salt('bf', 10)), 'Accountant One', 'ACCOUNTANT'),
    ('owner1',      crypt('owner123',      gen_salt('bf', 10)), 'Owner One',      'OWNER')
ON CONFLICT (username) DO NOTHING;