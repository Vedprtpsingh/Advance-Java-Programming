package com.cdac.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cdac.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction,Integer> {}
