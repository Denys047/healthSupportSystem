package com.faifly.healthsupportsystem.service;

import com.faifly.healthsupportsystem.domain.entity.Doctor;
import com.faifly.healthsupportsystem.exception.ResourceNotFoundException;
import com.faifly.healthsupportsystem.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.faifly.healthsupportsystem.common.Constants.NOT_FOUND_DOCTOR;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository repository;

    public Doctor getById(Integer id) {
        return repository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(NOT_FOUND_DOCTOR.formatted(id))
                );
    }

}
