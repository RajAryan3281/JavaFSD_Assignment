package com.example.bank.repository;


import com.example.bank.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoanRepo extends JpaRepository<Loan, Long> {
	
	List<Loan> findByAmountGreaterThan(double amount);
    List<Loan> findByAmountLessThan(double amount);


}
