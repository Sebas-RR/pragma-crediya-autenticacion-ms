CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE users (
  id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  name         VARCHAR(100)   NOT NULL,
  last_name    VARCHAR(100)   NOT NULL,
  birth_date   DATE           NOT NULL,
  address      VARCHAR(200)   NOT NULL,
  phone        VARCHAR(20)    NOT NULL,
  email        VARCHAR(120)   NOT NULL UNIQUE,
  base_salary  NUMERIC(15,2)  NOT NULL CHECK (base_salary >= 0)
);

CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_last_name ON users(last_name);
