package com.shahulsayyed.hospitalmanagement.service;

import com.shahulsayyed.hospitalmanagement.entity.Appointment;
import com.shahulsayyed.hospitalmanagement.entity.Doctor;
import com.shahulsayyed.hospitalmanagement.entity.Patient;
import com.shahulsayyed.hospitalmanagement.repository.AppointmentRepository;
import com.shahulsayyed.hospitalmanagement.repository.DoctorRepository;
import com.shahulsayyed.hospitalmanagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long patientId, Long doctorId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        if(appointment.getId() != null)
            throw new IllegalArgumentException("Appointment Id for new appointment " +
                    "should be null");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment); // To maintain bidirectional consistency.

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reassignDoctorToAppointment(Long appointmentId, Long newDoctorId){
        Appointment savedAppointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(newDoctorId).orElseThrow();

        savedAppointment.setDoctor(doctor);
        doctor.getAppointments().add(savedAppointment);

        return savedAppointment;
    }
}
