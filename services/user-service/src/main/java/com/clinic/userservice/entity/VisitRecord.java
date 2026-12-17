package com.clinic.userservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "visit_records")
public class VisitRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String diagnosis;

    private String note;

    @ManyToOne
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;
}