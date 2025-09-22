package com.faifly.healthsupportsystem.service;

import com.faifly.healthsupportsystem.domain.entity.Patient;
import com.faifly.healthsupportsystem.exception.ResourceNotFoundException;
import com.faifly.healthsupportsystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.faifly.healthsupportsystem.common.Constants.NOT_FOUND_PATIENT;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository repository;

    public Patient getById(Integer id) {
        return repository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(NOT_FOUND_PATIENT.formatted(id))
                );
    }

}
