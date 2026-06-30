package com.cdac.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cdac.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient,Integer> {}
