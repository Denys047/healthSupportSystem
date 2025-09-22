CREATE INDEX idx_visit_doctor_time
    ON visit (doctor_id, start_date_time, end_date_time);

CREATE INDEX idx_visit_patient_time
    ON visit (patient_id, start_date_time, end_date_time);
