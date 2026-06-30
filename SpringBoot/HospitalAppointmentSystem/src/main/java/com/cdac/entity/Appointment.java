package com.cdac.entity;

import jakarta.persistence.*;

@Entity
public class Appointment {
    @Id
    private int appointmentId;
    private int patientId;
    private String doctorName;
    private String date;
}
