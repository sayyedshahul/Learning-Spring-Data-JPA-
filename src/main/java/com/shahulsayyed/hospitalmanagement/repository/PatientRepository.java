package com.shahulsayyed.hospitalmanagement.repository;

import com.shahulsayyed.hospitalmanagement.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
