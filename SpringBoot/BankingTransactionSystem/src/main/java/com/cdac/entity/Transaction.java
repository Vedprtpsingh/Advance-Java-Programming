package com.cdac.entity;

import jakarta.persistence.*;

@Entity
public class Transaction {
    @Id
    private int transactionId;
    private int accountId;
    private String type;
    private double amount;
}
