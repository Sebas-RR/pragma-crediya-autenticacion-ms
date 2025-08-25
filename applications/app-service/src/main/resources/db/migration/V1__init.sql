CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE rol (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  nombre VARCHAR(50) NOT NULL UNIQUE,
  descripcion VARCHAR(200)
);

CREATE TABLE usuario (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  nombre VARCHAR(80) NOT NULL,
  apellido VARCHAR(80) NOT NULL,
  email VARCHAR(120) NOT NULL UNIQUE,
  documento_identidad VARCHAR(40),
  telefono VARCHAR(30),
  salario_base NUMERIC(15,2) NOT NULL
    CHECK (salario_base >= 0 AND salario_base <= 15000000),
  fecha_nacimiento DATE,
  id_rol UUID REFERENCES rol(id)
);