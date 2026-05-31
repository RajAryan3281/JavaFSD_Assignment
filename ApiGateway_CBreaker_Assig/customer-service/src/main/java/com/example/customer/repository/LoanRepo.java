package com.example.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer.entity.Loan;
import java.util.List;

public interface LoanRepo extends JpaRepository<Loan, Long> {
	List<Loan> findByStatus(String status);

}
