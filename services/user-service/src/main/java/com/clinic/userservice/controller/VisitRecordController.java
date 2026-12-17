package com.clinic.userservice.controller;

import com.clinic.userservice.entity.VisitRecord;
import com.clinic.userservice.repository.VisitRecordRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VisitRecordController {

    private final VisitRecordRepository visitRecordRepository;

    public VisitRecordController(VisitRecordRepository visitRecordRepository) {
        this.visitRecordRepository = visitRecordRepository;
    }

    @GetMapping("/visit-records")
    public List<VisitRecord> getVisitRecords() {
        return visitRecordRepository.findAll();
    }

    @PostMapping("/visit-records")
    public VisitRecord createVisitRecord(
            @RequestBody VisitRecord visitRecord) {

        return visitRecordRepository.save(visitRecord);
    }
}