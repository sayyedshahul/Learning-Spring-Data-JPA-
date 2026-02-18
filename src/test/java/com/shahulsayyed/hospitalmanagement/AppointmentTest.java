package com.shahulsayyed.hospitalmanagement;

import com.shahulsayyed.hospitalmanagement.entity.Appointment;
import com.shahulsayyed.hospitalmanagement.service.AppointmentService;
import com.shahulsayyed.hospitalmanagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentTest {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientService patientService;

    @Test
    public void testAppointmentService(){
        Appointment appointment1 = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026, 02, 18, 14, 30))
                .reason("Hair")
                .build();

        Appointment appointment2 = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026, 02, 21, 14, 30))
                .reason("Eye check up")
                .build();

        Appointment appointment3 = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026, 02, 25, 14, 30))
                .reason("Stomach pain")
                .build();

        Appointment savedAppointment1 = appointmentService.createNewAppointment(appointment1, 3L, 2L);
        Appointment savedAppointment2 = appointmentService.createNewAppointment(appointment2, 3L, 1L);
        Appointment savedAppointment3 = appointmentService.createNewAppointment(appointment3, 3L, 3L);

        System.out.println(savedAppointment1);
        System.out.println(savedAppointment2);
        System.out.println(savedAppointment3);

        patientService.deletePatient(3L);

        //System.out.println(appointmentService.reassignDoctorToAppointment(1L, 1L));
    }

}
