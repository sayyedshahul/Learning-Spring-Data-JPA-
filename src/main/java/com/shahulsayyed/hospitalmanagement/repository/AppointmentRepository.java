package com.shahulsayyed.hospitalmanagement.repository;

import com.shahulsayyed.hospitalmanagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}