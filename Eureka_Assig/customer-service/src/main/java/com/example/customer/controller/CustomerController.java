package com.example.customer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import com.example.customer.entity.Customer;
import com.example.customer.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {

	@Autowired
	private CustomerService service;

	//INSERT
	@PostMapping
	public Customer save(@RequestBody Customer c) {
		return service.save(c);
	}

	//GET ALL
	@GetMapping
	public List<Customer> getAll() {
		return service.getAll();
	}

	//GET BY ID
	@GetMapping("/{id}")
	public Customer getById(@PathVariable Long id) {
		return service.getById(id);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.delete(id);
		return "Deleted";
	}

	@PostMapping("/update-balance")
	public String updateBalance(@RequestBody Map<String, Object> request) {

		Long accountId = Long.valueOf(request.get("accountId").toString());
		double amount = Double.parseDouble(request.get("amount").toString());
		String type = request.get("type").toString();

		return service.updateBalance(accountId, amount, type);
	}

}
