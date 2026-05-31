package com.example.transaction.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.transaction.entity.Transaction;
import com.example.transaction.repository.TransactionRepo;

import java.util.List;
import java.util.HashMap;
import java.util.Map;


@Service
public class TransactionService {

	@Autowired
	private TransactionRepo repo;

	@Autowired
	private RestTemplate restTemplate; // ✅ ADD THIS

	//INSERT + UPDATE BALANCE
	public Transaction save(Transaction t) {

		// 1. Save transaction
		Transaction saved = repo.save(t);

		// 2. Prepare request body
		Map<String, Object> request = new HashMap<>();
		request.put("accountId", t.getAccountId());
		request.put("amount", t.getAmount());
		request.put("type", t.getType());

		// 3. Call Customer-Service using Eureka
		String url = "http://CUSTOMER-SERVICE/customers/update-balance";

		restTemplate.postForObject(url, request, String.class);
		return saved;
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
