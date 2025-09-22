package com.faifly.healthsupportsystem.repository;

import com.faifly.healthsupportsystem.domain.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

}
