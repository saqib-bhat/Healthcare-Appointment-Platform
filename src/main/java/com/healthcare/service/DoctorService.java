package com.healthcare.service;

import com.healthcare.dto.DoctorDTO;
import com.healthcare.entity.Doctor;

import java.util.List;

public interface DoctorService {

    Doctor registerDoctor(DoctorDTO doctorDTO);

    List<Doctor> getAllDoctors();

    Doctor getDoctorById(Long doctorId);
}