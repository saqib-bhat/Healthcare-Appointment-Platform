package com.healthcare.service.impl;

import com.healthcare.dto.PatientDTO;
import com.healthcare.entity.Patient;
import com.healthcare.entity.User;
import com.healthcare.exception.ResourceNotFoundException;
import com.healthcare.pattern.factory.UserFactory;
import com.healthcare.repository.PatientRepository;
import com.healthcare.service.PatientService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    public PatientServiceImpl(
            PatientRepository patientRepository,PasswordEncoder passwordEncoder) {

        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Patient registerPatient(
            PatientDTO patientDTO) {

        User user = UserFactory.createPatientUser(
                patientDTO.getFullName(),
                patientDTO.getEmail(),
                passwordEncoder.encode("patient123")
        );

        Patient patient = new Patient();

        patient.setUser(user);
        patient.setAge(patientDTO.getAge());
        patient.setGender(patientDTO.getGender());
        patient.setPhoneNumber(
                patientDTO.getPhoneNumber());

        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {

        return patientRepository.findAll();
    }

    @Override
    public Patient getPatientById(Long patientId) {

        return patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found"));
    }
}