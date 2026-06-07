package com.healthcare.repository;

import com.healthcare.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DoctorRepository
        extends JpaRepository<Doctor, Long> {

    List<Doctor> findBySpecialization(
            String specialization);

    @Query("""
            SELECT COUNT(d)
            FROM Doctor d
            """)
    Long getTotalDoctors();
}