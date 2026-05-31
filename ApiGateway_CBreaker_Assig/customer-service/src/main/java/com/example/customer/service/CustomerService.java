package com.example.customer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.customer.entity.Customer;
import com.example.customer.entity.Loan;
import com.example.customer.entity.Account;
import com.example.customer.repository.CustomerRepo;
import com.example.customer.repository.AccountRepo;
import java.util.Arrays;
import java.util.List;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepo repo;

	@Autowired
    private TransactionClient transactionClient;

	
	@Autowired
	private AccountRepo accountRepo;  

	public String updateBalance(Long accountId, double amount, String type) {

	    Account account = accountRepo.findById(accountId).orElse(null);

	    if (account != null) {

	        if (type.equalsIgnoreCase("credit")) {
	            account.setBalance(account.getBalance() + amount);
	        } else if (type.equalsIgnoreCase("debit")) {
	            account.setBalance(account.getBalance() - amount);
	        }

	        accountRepo.save(account);
	    }

	    return "Balance Updated";
	}

	public Customer save(Customer c) {

		if (c.getLoans() != null) {
			for (Loan loan : c.getLoans()) {
				loan.setCustomer(c);
			}
		}

		return repo.save(c);
	}
	

	public List<Customer> getAll() {
		return repo.findAll();
	}

	public Customer getById(Long id) {

		Customer customer = repo.findById(id).orElse(null);

		if (customer != null && customer.getAccount() != null) {

			String url = "http://TRANSACTION-SERVICE/transactions/account/" + customer.getAccount().getId();

			//CALL THROUGH CIRCUIT BREAKER CLASS
			Object[] transactions = transactionClient.getTransactions(url);

			System.out.println("Transactions: " + Arrays.toString(transactions));
		}

		return customer;
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}

}
