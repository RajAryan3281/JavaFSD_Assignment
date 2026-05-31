package com.example.transaction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.transaction.entity.Transaction;
import com.example.transaction.service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

	@Autowired
	private TransactionService service;

	// INSERT
	@PostMapping
	public Transaction save(@RequestBody Transaction t) {
		return service.save(t);
	}

	// GET ALL
	@GetMapping
	public List<Transaction> getAll() {
		return service.getAll();
	}

	// GET BY ACCOUNT ID
	@GetMapping("/account/{id}")
	public List<Transaction> getByAccount(@PathVariable Long id) {
		return service.getByAccount(id);
	}

	// DELETE
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.delete(id);
		return "Deleted";
	}

}
