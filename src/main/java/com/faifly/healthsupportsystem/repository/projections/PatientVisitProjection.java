package com.faifly.healthsupportsystem.repository.projections;

import java.time.LocalDateTime;

public interface PatientVisitProjection {

    Integer getPatientId();

    String getPatientFirstName();

    String getPatientLastName();

    Long getTotalCount();

    LocalDateTime getStartDateTime();

    LocalDateTime getEndDateTime();

    String getDoctorFirstName();

    String getDoctorLastName();

    Long getTotalPatients();

}
