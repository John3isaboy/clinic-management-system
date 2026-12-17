package com.clinic.userservice.repository;

import com.clinic.userservice.entity.VisitRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitRecordRepository extends JpaRepository<VisitRecord, Long> {
}