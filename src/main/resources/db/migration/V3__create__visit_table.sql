CREATE TABLE visit
(
    id              INT AUTO_INCREMENT NOT NULL,
    start_date_time DATETIME           NOT NULL,
    end_date_time   DATETIME           NOT NULL,
    patient_id      INT                NOT NULL,
    doctor_id       INT                NOT NULL,
    CONSTRAINT pk_visit PRIMARY KEY (id)
);

ALTER TABLE visit
    ADD CONSTRAINT FK_VISIT_ON_DOCTOR FOREIGN KEY (doctor_id) REFERENCES doctor (id);

ALTER TABLE visit
    ADD CONSTRAINT FK_VISIT_ON_PATIENT FOREIGN KEY (patient_id) REFERENCES patient (id);