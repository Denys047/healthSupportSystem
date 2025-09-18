CREATE TABLE doctor
(
    id         INT AUTO_INCREMENT NOT NULL,
    first_name VARCHAR(255)       NOT NULL,
    last_name  VARCHAR(255)       NOT NULL,
    timezone   VARCHAR(50)        NOT NULL,
    CONSTRAINT pk_doctor PRIMARY KEY (id)
);