package com.example.bank.service;


import com.example.bank.entity.Transaction;
import com.example.bank.repository.TransactionRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
	

	@Autowired
	private TransactionRepo repo;

	// INSERT
	public Transaction saveTransaction(Transaction transaction) {
		return repo.save(transaction);
	}

	// UPDATE
	public Transaction updateTransaction(Transaction transaction) {
		return repo.save(transaction);
	}

	// DELETE
	public void deleteTransaction(Long id) {
		repo.deleteById(id);
	}

	// findAll (sorted by amount DESC)
	public List<Transaction> getAllTransactions() {
		return repo.findAll(Sort.by("amount").descending());
	}

	public Transaction getTransactionById(Long id) {
		return repo.findById(id).orElse(null);
	}

	// GreaterThan
	public List<Transaction> getTransactionsGreaterThan(double amount) {
		return repo.findByAmountGreaterThan(amount);
	}

	// LessThan
	public List<Transaction> getTransactionsLessThan(double amount) {
		return repo.findByAmountLessThan(amount);
	}

}
