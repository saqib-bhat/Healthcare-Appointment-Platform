package com.healthcare.service;

import com.healthcare.dto.AppointmentRequestDTO;
import com.healthcare.entity.Appointment;

import java.util.List;

public interface AppointmentService {

    Appointment bookAppointment(
            AppointmentRequestDTO requestDTO);

    List<Appointment> getAllAppointments();

    List<Appointment> getAppointmentsByDoctor(
            Long doctorId);

    List<Appointment> getAppointmentsByPatient(
            Long patientId);

    Appointment getAppointmentById(
            Long appointmentId);

    Appointment cancelAppointment(
            Long appointmentId);
}