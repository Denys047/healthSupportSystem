package com.faifly.healthsupportsystem.service;

import com.faifly.healthsupportsystem.controller.request.CreateVisitRequest;
import com.faifly.healthsupportsystem.controller.request.SearchVisitRequest;
import com.faifly.healthsupportsystem.controller.response.PatientResponse;
import com.faifly.healthsupportsystem.controller.response.PatientSearchResponse;
import com.faifly.healthsupportsystem.controller.response.VisitResponse;
import com.faifly.healthsupportsystem.domain.entity.Doctor;
import com.faifly.healthsupportsystem.domain.entity.Patient;
import com.faifly.healthsupportsystem.exception.VisitConflictException;
import com.faifly.healthsupportsystem.repository.VisitRepository;
import com.faifly.healthsupportsystem.repository.projections.PatientVisitProjection;
import com.faifly.healthsupportsystem.service.mapper.VisitMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

import static com.faifly.healthsupportsystem.common.Constants.*;
import static java.util.stream.Collectors.*;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final DoctorService doctorService;
    private final PatientService patientService;
    private final VisitRepository repository;
    private final VisitMapper visitMapper;

    public void create(CreateVisitRequest visit) {
        Patient patient = patientService.getById(visit.patientId());
        Doctor doctor = doctorService.getById(visit.doctorId());

        if (isTaken(visit)) {
            throw new VisitConflictException(VISIT_CONFLICT_MESSAGE);
        }

        repository.save(visitMapper.toEntity(visit, doctor, patient));
    }

    public PatientSearchResponse findByFilter(SearchVisitRequest visitSearch) {
        int offset = visitSearch.page() * visitSearch.size();

        List<PatientVisitProjection> visitPjs = repository.findPatientsWithLastVisitsAndCounts(
                visitSearch.patientName(),
                visitSearch.doctorIds(),
                offset,
                visitSearch.size()
        );

        if (visitPjs.isEmpty()) {
            return new PatientSearchResponse(Collections.emptyList(), 0L);
        }

        return new PatientSearchResponse(
                mapProjectionsToPatients(visitPjs),
                visitPjs.getFirst().getTotalCount()
        );

    }

    private List<PatientResponse> mapProjectionsToPatients(List<PatientVisitProjection> projections) {
        return groupVisitsByPatient(projections).entrySet().stream()
                .map(this::mapToPatientResponse)
                .toList();
    }

    private Map<Integer, List<PatientVisitProjection>> groupVisitsByPatient(List<PatientVisitProjection> projections) {
        return projections.stream().collect(groupingBy(PatientVisitProjection::getPatientId));
    }

    private PatientResponse mapToPatientResponse(Map.Entry<Integer, List<PatientVisitProjection>> entry) {
        List<VisitResponse> visitResponses = entry.getValue().stream()
                .map(visitMapper::toVisitResponse)
                .toList();

        PatientVisitProjection patientInfo = entry.getValue().getFirst();

        return new PatientResponse(
                patientInfo.getPatientFirstName(),
                patientInfo.getPatientLastName(),
                visitResponses
        );
    }

    private boolean isTaken(CreateVisitRequest visit) {
        return (repository.isVisitSlotTaken(visit.doctorId(),
                visit.patientId(),
                visit.start(),
                visit.end())) != 0;
    }

}
