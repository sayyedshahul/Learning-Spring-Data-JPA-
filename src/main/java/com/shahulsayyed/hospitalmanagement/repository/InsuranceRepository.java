package com.shahulsayyed.hospitalmanagement.repository;

import com.shahulsayyed.hospitalmanagement.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}