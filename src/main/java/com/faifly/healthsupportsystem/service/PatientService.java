package com.faifly.healthsupportsystem.service;

import com.faifly.healthsupportsystem.controller.response.*;
import com.faifly.healthsupportsystem.domain.entity.Doctor;
import com.faifly.healthsupportsystem.domain.entity.Patient;
import com.faifly.healthsupportsystem.domain.entity.Visit;
import com.faifly.healthsupportsystem.exception.ResourceNotFoundException;
import com.faifly.healthsupportsystem.repository.DoctorRepository;
import com.faifly.healthsupportsystem.repository.PatientRepository;
import com.faifly.healthsupportsystem.repository.VisitRepository;
import com.faifly.healthsupportsystem.repository.projections.DoctorTotalPatients;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.faifly.healthsupportsystem.common.Constants.NOT_FOUND_PATIENT;
import static java.util.stream.Collectors.*;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final VisitRepository visitRepository;
    private final DoctorRepository doctorRepository;

    public Patient getById(Integer id) {
        return patientRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(NOT_FOUND_PATIENT.formatted(id))
                );
    }

    public PatientSearchResponse search(Pageable pageable, String search, List<Integer> doctorIds) {
        Page<Integer> patientIdsPage = patientRepository.searchIds(search, doctorIds, pageable);

        if (patientIdsPage.isEmpty()) {
            return new PatientSearchResponse(Collections.emptyList(), 0);
        }

        return new PatientSearchResponse(
                patientResponses(visitRepository.findLastVisitsForPatients(patientIdsPage.getContent(), doctorIds), doctorIds),
                (int) patientIdsPage.getTotalElements()
        );
    }

    private List<PatientResponse> patientResponses(List<Visit> visits, List<Integer> doctorIds) {
        Map<Integer, Long> totalPatients = totalPatientsPerDoctor(doctorIds);

        Map<Patient, List<Visit>> visitsByPatient = visits.stream()
                .collect(Collectors.groupingBy(Visit::getPatient));

        return visitsByPatient.entrySet().stream()
                .map(entry -> {
                    Patient patient = entry.getKey();
                    List<VisitResponse> visitResponses = entry.getValue().stream()
                            .map(visit -> {
                                Doctor doctor = visit.getDoctor();
                                return new VisitResponse(
                                        visit.getStartDateTime(),
                                        visit.getEndDateTime(),
                                        new DoctorResponse(
                                                doctor.getFirstName(),
                                                doctor.getLastName(),
                                                totalPatients.getOrDefault(doctor.getId(), 0L)
                                        )
                                );
                            })
                            .toList();

                    return new PatientResponse(
                            patient.getFirstName(),
                            patient.getLastName(),
                            visitResponses
                    );
                })
                .toList();
    }

    private Map<Integer, Long> totalPatientsPerDoctor(List<Integer> doctorIds) {
        return doctorRepository.countTotalPatientsPerDoctor(doctorIds)
                .stream()
                .collect(toMap(DoctorTotalPatients::getDoctorId, DoctorTotalPatients::getTotalPatients));
    }

}
