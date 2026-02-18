package com.shahulsayyed.hospitalmanagement.repository;

import com.shahulsayyed.hospitalmanagement.dto.BloodGroupResponseDto;
import com.shahulsayyed.hospitalmanagement.entity.BloodGroup;
import com.shahulsayyed.hospitalmanagement.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Patient findByName(String name);
    Patient findByBirthDate(LocalDate birthDate);
    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);
    Patient findByNameLike(String name);
    List<Patient> findByNameContaining(String s);
    List<Patient> findByNameContainingOrderByIdDesc(String name);
    List<Patient> findByNameContainingIgnoreCaseOrderByIdDesc(String name);

    @Query("SELECT p FROM Patient p where p.bloodGroup = :bloodGroup")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroup bloodGroup);

    @Query("SELECT p FROM Patient p where p.birthDate > :birthDate")
    List<Patient> findByBirthDateGreaterThanEqual(@Param("birthDate") LocalDate birthDate);

    @Query("select p.bloodGroup, Count(p) from Patient p group by p.bloodGroup")
    List<Object[]> countEachBloodGroupType();

    @Query(value = "select * from Patient", nativeQuery = true)
    Page<Patient> getAllPatients(Pageable pageable);

    @Transactional
    @Modifying
    @Query("UPDATE Patient p set p.name = :name where p.id = :id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);

    @Query("SELECT new com.shahulsayyed.hospitalmanagement.dto.BloodGroupResponseDto(p.bloodGroup, count(p)) from Patient p " +
            "group by p.bloodGroup")
    List<BloodGroupResponseDto> countEachBloodGroupType1();

    @Query("SELECT p from Patient p LEFT JOIN FETCH p.appointments")
    //@Query("SELECT p from Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
    List<Patient> findAllPatientsWithAppointments();
}
