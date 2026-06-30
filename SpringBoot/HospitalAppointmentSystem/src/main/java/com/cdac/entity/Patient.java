package com.cdac.entity;

import jakarta.persistence.*;

@Entity
public class Patient {
    @Id
    private int id;
    private String name;
    private String mobile;
}
