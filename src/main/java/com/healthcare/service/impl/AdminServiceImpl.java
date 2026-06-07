package com.healthcare.service.impl;

import com.healthcare.dto.DashboardDTO;
import com.healthcare.repository.AppointmentRepository;
import com.healthcare.repository.DoctorRepository;
import com.healthcare.repository.MedicalRecordRepository;
import com.healthcare.repository.PatientRepository;
import com.healthcare.service.AdminService;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl
        implements AdminService {

    private final DoctorRepository doctorRepository;

    private final PatientRepository patientRepository;

    private final AppointmentRepository appointmentRepository;

    private final MedicalRecordRepository medicalRecordRepository;

    public AdminServiceImpl(
            DoctorRepository doctorRepository,
            PatientRepository patientRepository,
            AppointmentRepository appointmentRepository,
            MedicalRecordRepository medicalRecordRepository) {

        this.doctorRepository =
                doctorRepository;

        this.patientRepository =
                patientRepository;

        this.appointmentRepository =
                appointmentRepository;

        this.medicalRecordRepository =
                medicalRecordRepository;
    }

    @Override
    public DashboardDTO
    getDashboardStatistics() {

        DashboardDTO dto =
                new DashboardDTO();

        dto.setTotalDoctors(
                doctorRepository.getTotalDoctors());

        dto.setTotalPatients(
                patientRepository.getTotalPatients());

        dto.setTotalAppointments(
                appointmentRepository
                        .getTotalAppointments());

        dto.setBookedAppointments(
                appointmentRepository
                        .getBookedAppointments());

        dto.setCancelledAppointments(
                appointmentRepository
                        .getCancelledAppointments());

        dto.setTotalMedicalRecords(
                medicalRecordRepository
                        .getTotalMedicalRecords());

        return dto;
    }
}