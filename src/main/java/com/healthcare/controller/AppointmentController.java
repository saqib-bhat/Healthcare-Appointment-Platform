package com.healthcare.controller;

import com.healthcare.dto.AppointmentRequestDTO;
import com.healthcare.entity.Appointment;
import com.healthcare.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService
            appointmentService;

    public AppointmentController(
            AppointmentService appointmentService) {

        this.appointmentService =
                appointmentService;
    }

    @PostMapping
    public Appointment bookAppointment(
            @RequestBody
            AppointmentRequestDTO requestDTO) {

        return appointmentService.bookAppointment(
                requestDTO);
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {

        return appointmentService
                .getAllAppointments();
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(
            @PathVariable Long id) {

        return appointmentService
                .getAppointmentById(id);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<Appointment>
    getDoctorAppointments(
            @PathVariable Long doctorId) {

        return appointmentService
                .getAppointmentsByDoctor(
                        doctorId);
    }

    @GetMapping("/patient/{patientId}")
    public List<Appointment>
    getPatientAppointments(
            @PathVariable Long patientId) {

        return appointmentService
                .getAppointmentsByPatient(
                        patientId);
    }

    @PutMapping("/cancel/{id}")
    public Appointment cancelAppointment(
            @PathVariable Long id) {

        return appointmentService
                .cancelAppointment(id);
    }
}