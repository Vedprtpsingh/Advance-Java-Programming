package com.cdac.entity;

import jakarta.persistence.*;

@Entity
public class Account {
    @Id
    private int accountId;
    private String name;
    private double balance;
}
