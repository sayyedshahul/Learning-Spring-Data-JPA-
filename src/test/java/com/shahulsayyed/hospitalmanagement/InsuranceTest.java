package com.shahulsayyed.hospitalmanagement;

import com.shahulsayyed.hospitalmanagement.entity.Insurance;
import com.shahulsayyed.hospitalmanagement.entity.Patient;
import com.shahulsayyed.hospitalmanagement.service.InsuranceService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;

    @Test
    public void testInsuranceService(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030, 12, 31))
                .build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);

        Patient updatedPatient = insuranceService.dissociatePatientFromInsurance(patient.getId());
        System.out.println(updatedPatient);
    }
}
