package com.example.customer.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class TransactionClient {

	@Autowired
	private RestTemplate restTemplate;

	@CircuitBreaker(name = "transactionService", fallbackMethod = "fallbackTransactions")
	public Object[] getTransactions(String url) {
		return restTemplate.getForObject(url, Object[].class);
	}

	public Object[] fallbackTransactions(String url, Exception ex) {

		System.out.println("FALLBACK EXECUTED: Transaction Service DOWN");

		return new Object[] { "Transaction Service is DOWN", "Fallback response returned" };
	}

}
