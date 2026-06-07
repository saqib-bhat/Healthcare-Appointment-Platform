package com.healthcare.controller;

import com.healthcare.dto.MedicalRecordDTO;
import com.healthcare.entity.MedicalRecord;
import com.healthcare.service.MedicalRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
public class MedicalRecordController {

    private final MedicalRecordService
            medicalRecordService;

    public MedicalRecordController(
            MedicalRecordService medicalRecordService) {

        this.medicalRecordService =
                medicalRecordService;
    }

    @PostMapping
    public MedicalRecord addMedicalRecord(
            @RequestBody
            MedicalRecordDTO medicalRecordDTO) {

        return medicalRecordService
                .addMedicalRecord(
                        medicalRecordDTO);
    }

    @GetMapping
    public List<MedicalRecord> getAllRecords() {

        return medicalRecordService
                .getAllRecords();
    }

    @GetMapping("/{id}")
    public MedicalRecord getRecordById(
            @PathVariable Long id) {

        return medicalRecordService
                .getRecordById(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<MedicalRecord>
    getPatientRecords(
            @PathVariable Long patientId) {

        return medicalRecordService
                .getPatientRecords(patientId);
    }
}