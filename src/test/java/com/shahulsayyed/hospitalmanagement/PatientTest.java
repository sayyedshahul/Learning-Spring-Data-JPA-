package com.shahulsayyed.hospitalmanagement;

import com.shahulsayyed.hospitalmanagement.dto.BloodGroupResponseDto;
import com.shahulsayyed.hospitalmanagement.entity.BloodGroup;
import com.shahulsayyed.hospitalmanagement.entity.Patient;
import com.shahulsayyed.hospitalmanagement.repository.PatientRepository;
import com.shahulsayyed.hospitalmanagement.service.PatientService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> patientList = patientRepository.findAllPatientsWithAppointments();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethod(){
        Patient p1 = patientService.getPatientById(1L);
        System.out.println(p1);
    }

    @Test
    public void testFindByMethods(){
        Patient p1 = patientRepository.findByName("Diya Patel");
        System.out.println(p1);

        LocalDate birthDate = LocalDate.of(1993, 07, 11);
        Patient p2 = patientRepository.findByBirthDate(birthDate);
        System.out.println(p2);

        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(birthDate, "neha.iyer@example.com");
        System.out.println(patientList);
    }

    @Test
    public void testFindByLikeMethods(){
        Patient p1 = patientRepository.findByNameLike("%Patel%");
        System.out.println(p1);
    }

    @Test
    public void testFindByContainingMethods(){
        //List<Patient> patientList = patientRepository.findByNameContainingOrderByIdDesc("Di");
        List<Patient> patientList = patientRepository.findByNameContainingIgnoreCaseOrderByIdDesc("di");
        System.out.println(patientList);
    }

    @Test
    public void testFindByBloodGroupMethod(){
        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroup.O_POSITIVE);
        System.out.println(patientList);
    }

    @Test
    public void testFindByBirthDateAfterMethod(){

        List<Patient> patientList = patientRepository.findByBirthDateGreaterThanEqual(LocalDate.of(1990, 05, 10));
        System.out.println(patientList);
    }

    @Test
    public void testGroupBY(){
        List<Object[]> bloodGroupCount = patientRepository.countEachBloodGroupType();
        for(Object[] row: bloodGroupCount){
            System.out.println(row[0] + " " + row[1]);
        }
    }

//    @Test
//    public void testNativeQueryMethod(){
//        List<Patient> patients = patientRepository.getAllPatients();
//        for(Patient patient: patients){
//            System.out.println(patient);
//        }
//    }

    @Test
    public void testUpdateMethod(){
        int result = patientRepository.updateNameWithId("Kabir Singh Ahluwalia", 5L);
        System.out.println(result);
    }

    @Test
    public void testBloodGroupResponseDtoMethod(){
        List<BloodGroupResponseDto> bloodGroupResponseList = patientRepository.countEachBloodGroupType1();
        for(BloodGroupResponseDto bloodGroupResponseDto: bloodGroupResponseList) {
            System.out.println(bloodGroupResponseDto);
        }
    }

    @Test
    public void testFindAllPatientsPageable(){
        Page<Patient> patientList = patientRepository.getAllPatients(PageRequest.of(0, 2, Sort.by("name")));
        for(Patient patient: patientList) {
            System.out.println(patient);
        }
    }
}
