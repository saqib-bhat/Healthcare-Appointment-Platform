package com.healthcare.repository;

import com.healthcare.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PatientRepository
        extends JpaRepository<Patient, Long> {

    @Query("""
            SELECT COUNT(p)
            FROM Patient p
            """)
    Long getTotalPatients();
}