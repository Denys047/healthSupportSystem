ALTER TABLE patient
    ADD FULLTEXT INDEX idx_fulltext_patient_name (first_name, last_name);