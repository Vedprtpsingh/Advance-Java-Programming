package com.cdac.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cdac.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment,Integer> {}
