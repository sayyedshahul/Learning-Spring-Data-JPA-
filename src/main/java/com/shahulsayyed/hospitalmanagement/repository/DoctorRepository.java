package com.shahulsayyed.hospitalmanagement.repository;

import com.shahulsayyed.hospitalmanagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}