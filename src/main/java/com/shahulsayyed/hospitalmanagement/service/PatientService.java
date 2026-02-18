package com.shahulsayyed.hospitalmanagement.service;

import com.shahulsayyed.hospitalmanagement.repository.PatientRepository;
import com.shahulsayyed.hospitalmanagement.entity.Patient;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    @Transactional
    public Patient getPatientById(Long id){
        Patient p1 = patientRepository.findById(id).orElseThrow();

        Patient p2 = patientRepository.findById(id).orElseThrow();

        p1.setName("Kamlesh Sharma");
        System.out.println(p1 == p2);
        return p1;
    }

    @Transactional
    public void deletePatient(Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id:" + patientId));

        patientRepository.delete(patient);
    }   
}
