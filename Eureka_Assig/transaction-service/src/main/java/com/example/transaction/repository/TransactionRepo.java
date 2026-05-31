package com.example.transaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.transaction.entity.Transaction;
import java.util.List;

public interface TransactionRepo extends JpaRepository<Transaction, Long> {

	// Custom query
	List<Transaction> findByAccountId(Long accountId);

}
