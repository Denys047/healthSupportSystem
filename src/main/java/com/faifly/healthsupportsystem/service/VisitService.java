package com.faifly.healthsupportsystem.service;

import com.faifly.healthsupportsystem.controller.request.CreateVisitRequest;
import com.faifly.healthsupportsystem.domain.entity.Doctor;
import com.faifly.healthsupportsystem.domain.entity.Patient;
import com.faifly.healthsupportsystem.exception.VisitConflictException;
import com.faifly.healthsupportsystem.repository.VisitRepository;
import com.faifly.healthsupportsystem.service.mapper.VisitMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import static com.faifly.healthsupportsystem.common.Constants.*;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final DoctorService doctorService;
    private final PatientService patientService;
    private final VisitRepository visitRepository;
    private final VisitMapper visitMapper;

    public void create(CreateVisitRequest request) {
        Patient patient = patientService.getById(request.patientId());
        Doctor doctor = doctorService.getById(request.doctorId());

        if (visitRepository.isVisitSlotTaken(request.doctorId(),
                request.start(),
                request.end())) {

            throw new VisitConflictException(VISIT_CONFLICT_MESSAGE);
        }

        visitRepository.save(visitMapper.toEntity(request, doctor, patient));
    }

}
