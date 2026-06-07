package com.healthcare.repository;

import com.healthcare.entity.Appointment;
import com.healthcare.entity.Doctor;
import com.healthcare.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctor(
            Doctor doctor);

    List<Appointment> findByPatient(
            Patient patient);

    List<Appointment> findByStatus(
            String status);

    @Query("""
            SELECT COUNT(a)
            FROM Appointment a
            """)
    Long getTotalAppointments();

    @Query("""
            SELECT COUNT(a)
            FROM Appointment a
            WHERE a.status='BOOKED'
            """)
    Long getBookedAppointments();

    @Query("""
            SELECT COUNT(a)
            FROM Appointment a
            WHERE a.status='CANCELLED'
            """)
    Long getCancelledAppointments();
}