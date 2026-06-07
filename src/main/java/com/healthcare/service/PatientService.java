package com.healthcare.service;

import com.healthcare.dto.PatientDTO;
import com.healthcare.entity.Patient;

import java.util.List;

public interface PatientService {

    Patient registerPatient(PatientDTO patientDTO);

    List<Patient> getAllPatients();

    Patient getPatientById(Long patientId);
}