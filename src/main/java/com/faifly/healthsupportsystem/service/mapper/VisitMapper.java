package com.faifly.healthsupportsystem.service.mapper;

import com.faifly.healthsupportsystem.controller.request.CreateVisitRequest;
import com.faifly.healthsupportsystem.controller.response.VisitResponse;
import com.faifly.healthsupportsystem.domain.entity.Doctor;
import com.faifly.healthsupportsystem.domain.entity.Patient;
import com.faifly.healthsupportsystem.domain.entity.Visit;
import com.faifly.healthsupportsystem.repository.projections.PatientVisitProjection;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static com.faifly.healthsupportsystem.service.mapper.DoctorMapper.*;

@Mapper(componentModel = "spring")
public interface VisitMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "startDateTime", source = "request.start")
    @Mapping(target = "endDateTime", source = "request.end")
    Visit toEntity(CreateVisitRequest request, Doctor doctor, Patient patient);

    default VisitResponse toVisitResponse(PatientVisitProjection visit) {
        return new VisitResponse(
                visit.getStartDateTime(),
                visit.getEndDateTime(),
                toDoctorResponse(visit)
        );
    }

}
