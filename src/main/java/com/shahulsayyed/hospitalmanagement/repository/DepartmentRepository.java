package com.shahulsayyed.hospitalmanagement.repository;

import com.shahulsayyed.hospitalmanagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}