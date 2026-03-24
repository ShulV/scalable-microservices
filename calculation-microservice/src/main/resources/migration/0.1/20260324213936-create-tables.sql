--liquibase formatted sql
--changeset Shulpov Victor:20260324213936-create-tables splitStatements:true
CREATE TABLE IF NOT EXISTS experience_rates (
    id BIGSERIAL PRIMARY KEY,
    experience_years SMALLINT NOT NULL,
    effective_date DATE NOT NULL,
    average_salary BIGINT NOT NULL CHECK (average_salary >= 0)
);


CREATE TABLE IF NOT EXISTS level_rates (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    effective_date DATE NOT NULL,
    average_salary BIGINT NOT NULL CHECK (average_salary >= 0)
);