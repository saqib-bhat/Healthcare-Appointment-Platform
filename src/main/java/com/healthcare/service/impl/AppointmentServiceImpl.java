package com.healthcare.service.impl;

import com.healthcare.dto.AppointmentRequestDTO;
import com.healthcare.entity.Appointment;
import com.healthcare.entity.Doctor;
import com.healthcare.entity.Patient;
import com.healthcare.exception.ResourceNotFoundException;
import com.healthcare.pattern.singleton.AppointmentStatusManager;
import com.healthcare.repository.AppointmentRepository;
import com.healthcare.repository.DoctorRepository;
import com.healthcare.repository.PatientRepository;
import com.healthcare.service.AppointmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentServiceImpl
        implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentServiceImpl(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            PatientRepository patientRepository) {

        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public Appointment bookAppointment(
            AppointmentRequestDTO requestDTO) {

        Doctor doctor =
                doctorRepository.findById(
                                requestDTO.getDoctorId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Doctor not found"));

        Patient patient =
                patientRepository.findById(
                                requestDTO.getPatientId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Patient not found"));

        Appointment appointment =
                new Appointment();

        appointment.setDoctor(doctor);

        appointment.setPatient(patient);

        appointment.setAppointmentDateTime(
                requestDTO.getAppointmentDateTime());

        appointment.setStatus(
                AppointmentStatusManager
                        .getInstance()
                        .getDefaultStatus());

        return appointmentRepository.save(
                appointment);
    }

    @Override
    public List<Appointment> getAllAppointments() {

        return appointmentRepository.findAll();
    }

    @Override
    public List<Appointment> getAppointmentsByDoctor(
            Long doctorId) {

        Doctor doctor =
                doctorRepository.findById(doctorId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Doctor not found"));

        return appointmentRepository.findByDoctor(
                doctor);
    }

    @Override
    public List<Appointment> getAppointmentsByPatient(
            Long patientId) {

        Patient patient =
                patientRepository.findById(patientId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Patient not found"));

        return appointmentRepository.findByPatient(
                patient);
    }

    @Override
    public Appointment getAppointmentById(
            Long appointmentId) {

        return appointmentRepository.findById(
                        appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found"));
    }

    @Override
    public Appointment cancelAppointment(
            Long appointmentId) {

        Appointment appointment =
                appointmentRepository.findById(
                                appointmentId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Appointment not found"));

        appointment.setStatus(
                AppointmentStatusManager
                        .getInstance()
                        .getCancelledStatus());

        return appointmentRepository.save(
                appointment);
    }
}