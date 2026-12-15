package com.clinic.userservice.controller;

import com.clinic.userservice.entity.Appointment;
import com.clinic.userservice.repository.AppointmentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;

    public AppointmentController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping("/appointments")
    public List<Appointment> getAppointments() {
        return appointmentRepository.findAll();
    }

    @PostMapping("/appointments")
    public Appointment createAppointment(
            @RequestBody Appointment appointment) {

        appointment.setStatus("BOOKED");

        return appointmentRepository.save(appointment);
    }
}