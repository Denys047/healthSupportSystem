package com.faifly.healthsupportsystem.service.mapper;

import com.faifly.healthsupportsystem.controller.response.DoctorResponse;
import com.faifly.healthsupportsystem.repository.projections.PatientVisitProjection;

public interface DoctorMapper {

    static DoctorResponse toDoctorResponse(PatientVisitProjection visit) {
        return new DoctorResponse(
                visit.getDoctorFirstName(),
                visit.getDoctorLastName(),
                visit.getTotalPatients()
        );
    }

}
