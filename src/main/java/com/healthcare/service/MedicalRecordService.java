package com.healthcare.service;

import com.healthcare.dto.MedicalRecordDTO;
import com.healthcare.entity.MedicalRecord;

import java.util.List;

public interface MedicalRecordService {

    MedicalRecord addMedicalRecord(
            MedicalRecordDTO medicalRecordDTO);

    List<MedicalRecord> getPatientRecords(
            Long patientId);

    List<MedicalRecord> getAllRecords();

    MedicalRecord getRecordById(
            Long recordId);
}