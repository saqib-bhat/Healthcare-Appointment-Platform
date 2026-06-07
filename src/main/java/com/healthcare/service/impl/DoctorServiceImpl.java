package com.healthcare.service.impl;

import com.healthcare.dto.DoctorDTO;
import com.healthcare.entity.Doctor;
import com.healthcare.entity.User;
import com.healthcare.exception.ResourceNotFoundException;
import com.healthcare.pattern.factory.UserFactory;
import com.healthcare.repository.DoctorRepository;
import com.healthcare.service.DoctorService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;

    public DoctorServiceImpl(
            DoctorRepository doctorRepository,PasswordEncoder passwordEncoder) {

        this.doctorRepository = doctorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Doctor registerDoctor(DoctorDTO doctorDTO) {

        User user = UserFactory.createDoctorUser(
                doctorDTO.getFullName(),
                doctorDTO.getEmail(),
                passwordEncoder.encode("doctor123")
        );

        Doctor doctor = new Doctor();

        doctor.setUser(user);
        doctor.setSpecialization(
                doctorDTO.getSpecialization());

        doctor.setPhoneNumber(
                doctorDTO.getPhoneNumber());

        return doctorRepository.save(doctor);
    }

    @Override
    public List<Doctor> getAllDoctors() {

        return doctorRepository.findAll();
    }

    @Override
    public Doctor getDoctorById(Long doctorId) {

        return doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found"));
    }
}