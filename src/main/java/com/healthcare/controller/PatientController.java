package com.healthcare.controller;

import com.healthcare.dto.PatientDTO;
import com.healthcare.entity.Patient;
import com.healthcare.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(
            PatientService patientService) {

        this.patientService = patientService;
    }

    @PostMapping
    public Patient registerPatient(
            @Valid
            @RequestBody PatientDTO patientDTO) {

        return patientService.registerPatient(
                patientDTO);
    }

    @GetMapping
    public List<Patient> getAllPatients() {

        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(
            @PathVariable Long id) {

        return patientService.getPatientById(id);
    }
}