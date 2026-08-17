CREATE TABLE employees (
    id             BIGSERIAL PRIMARY KEY,
    first_name     VARCHAR(100) NOT NULL,
    last_name      VARCHAR(100) NOT NULL,
    email          VARCHAR(150) NOT NULL UNIQUE,
    phone_number   VARCHAR(20),
    job_title      VARCHAR(100),
    hire_date      DATE NOT NULL,
    salary         NUMERIC(12, 2),
    department_id  BIGINT REFERENCES departments (id) ON DELETE SET NULL,
    manager_id     BIGINT REFERENCES employees (id) ON DELETE SET NULL,
    created_at     TIMESTAMP NOT NULL DEFAULT now(),
    updated_at     TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX idx_employees_department_id ON employees (department_id);
CREATE INDEX idx_employees_manager_id ON employees (manager_id);
