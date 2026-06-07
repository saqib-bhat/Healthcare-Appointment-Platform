package com.healthcare.service.impl;

import com.healthcare.dto.MedicalRecordDTO;
import com.healthcare.entity.MedicalRecord;
import com.healthcare.entity.Patient;
import com.healthcare.exception.ResourceNotFoundException;
import com.healthcare.repository.MedicalRecordRepository;
import com.healthcare.repository.PatientRepository;
import com.healthcare.service.MedicalRecordService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MedicalRecordServiceImpl
        implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;

    private final PatientRepository patientRepository;

    public MedicalRecordServiceImpl(
            MedicalRecordRepository medicalRecordRepository,
            PatientRepository patientRepository) {

        this.medicalRecordRepository =
                medicalRecordRepository;

        this.patientRepository =
                patientRepository;
    }

    @Override
    public MedicalRecord addMedicalRecord(
            MedicalRecordDTO medicalRecordDTO) {

        Patient patient =
                patientRepository.findById(
                                medicalRecordDTO.getPatientId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Patient not found"));

        MedicalRecord medicalRecord =
                new MedicalRecord();

        medicalRecord.setPatient(patient);

        medicalRecord.setDiagnosis(
                medicalRecordDTO.getDiagnosis());

        medicalRecord.setPrescription(
                medicalRecordDTO.getPrescription());

        medicalRecord.setRecordDate(
                LocalDate.now());

        return medicalRecordRepository.save(
                medicalRecord);
    }

    @Override
    public List<MedicalRecord> getPatientRecords(
            Long patientId) {

        Patient patient =
                patientRepository.findById(patientId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Patient not found"));

        return medicalRecordRepository
                .findByPatient(patient);
    }

    @Override
    public List<MedicalRecord> getAllRecords() {

        return medicalRecordRepository.findAll();
    }

    @Override
    public MedicalRecord getRecordById(
            Long recordId) {

        return medicalRecordRepository.findById(
                        recordId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Medical Record not found"));
    }
}