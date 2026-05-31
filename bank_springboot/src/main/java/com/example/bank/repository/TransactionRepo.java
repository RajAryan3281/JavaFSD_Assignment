package com.example.bank.repository;


import com.example.bank.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepo extends JpaRepository<Transaction, Long> {

	List<Transaction> findByAmountGreaterThan(double amount);

	List<Transaction> findByAmountLessThan(double amount);

}
