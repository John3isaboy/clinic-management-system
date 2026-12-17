package com.clinic.userservice.service;

import com.clinic.userservice.entity.Appointment;
import com.clinic.userservice.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment createAppointment(
            Appointment appointment) {

        appointment.setStatus("BOOKED");

        return appointmentRepository.save(appointment);
    }
}