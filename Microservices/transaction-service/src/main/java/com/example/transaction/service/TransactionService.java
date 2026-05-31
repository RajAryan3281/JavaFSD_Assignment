package com.example.transaction.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.transaction.entity.Transaction;
import com.example.transaction.repository.TransactionRepo;

import java.util.List;

@Service
public class TransactionService {

	@Autowired
	private TransactionRepo repo;

	// Insert
	public Transaction save(Transaction t) {
		return repo.save(t);
	}

	// Get All
	public List<Transaction> getAll() {
		return repo.findAll();
	}

	// Get By Account Id
	public List<Transaction> getByAccount(Long accountId) {
		return repo.findByAccountId(accountId);
	}

	// Delete
	public void delete(Long id) {
		repo.deleteById(id);
	}

}
