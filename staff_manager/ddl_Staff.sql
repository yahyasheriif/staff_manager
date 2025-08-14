CREATE TABLE staff
(
    id           VARCHAR(255)     NOT NULL,
    name         VARCHAR(255),
    staff_title  VARCHAR(255),
    staff_salary DOUBLE PRECISION NOT NULL,
    CONSTRAINT pk_staff PRIMARY KEY (id)
);