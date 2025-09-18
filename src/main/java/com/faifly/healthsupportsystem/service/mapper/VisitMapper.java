package com.faifly.healthsupportsystem.service.mapper;

import com.faifly.healthsupportsystem.controller.request.CreateVisitRequest;
import com.faifly.healthsupportsystem.domain.entity.Doctor;
import com.faifly.healthsupportsystem.domain.entity.Patient;
import com.faifly.healthsupportsystem.domain.entity.Visit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VisitMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "startDateTime", source = "request.start")
    @Mapping(target = "endDateTime", source = "request.end")
    Visit toEntity(CreateVisitRequest request, Doctor doctor, Patient patient);

}
