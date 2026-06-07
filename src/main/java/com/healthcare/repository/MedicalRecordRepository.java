package com.healthcare.repository;

import com.healthcare.entity.MedicalRecord;
import com.healthcare.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MedicalRecordRepository
        extends JpaRepository<MedicalRecord, Long> {

    List<MedicalRecord> findByPatient(
            Patient patient);

    @Query("""
            SELECT COUNT(m)
            FROM MedicalRecord m
            """)
    Long getTotalMedicalRecords();
}