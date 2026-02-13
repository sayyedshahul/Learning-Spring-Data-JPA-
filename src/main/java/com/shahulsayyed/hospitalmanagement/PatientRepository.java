package com.shahulsayyed.hospitalmanagement;

import com.shahulsayyed.hospitalmanagement.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
