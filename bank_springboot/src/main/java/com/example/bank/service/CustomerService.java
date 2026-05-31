package com.example.bank.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.bank.entity.Customer;
import com.example.bank.repository.CustomerRepo;
import com.example.bank.entity.Loan;

@Service
public class CustomerService {
	@Autowired
	private CustomerRepo repo;

	public Customer save(Customer c) {

		// ✅ Fix OneToMany (Loan → Customer)
		if (c.getLoans() != null) {
			for (Loan loan : c.getLoans()) {
				loan.setCustomer(c);
			}
		}

		// ✅ Fix OneToOne (Account ↔ Customer)
		if (c.getAccount() != null) {
			c.getAccount().setCustomer(c);
		}

		return repo.save(c);
	}

	public Customer update(Customer c) {
		return save(c); // reuse same logic
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}

	public Customer findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	public List<Customer> findAllSorted() {
		return repo.findAll(Sort.by("name"));
	}

	public List<Customer> findByCity(String city) {
		return repo.findByCity(city);
	}
}
