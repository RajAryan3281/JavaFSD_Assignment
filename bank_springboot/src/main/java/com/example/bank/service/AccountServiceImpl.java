package com.example.bank.service;


import com.example.bank.entity.Account;
import com.example.bank.repository.AccountRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

	    @Autowired
	    private AccountRepo repo;

	    // INSERT
	    @Override
	    public Account saveAccount(Account account) {
	        return repo.save(account);
	    }

	    // UPDATE
	    @Override
	    public Account updateAccount(Account account) {
	        return repo.save(account);
	    }

	    // DELETE
	    @Override
	    public void deleteAccount(Long id) {
	        repo.deleteById(id);
	    }

	    // findAll (Sorted by balance DESC)
	    @Override
	    public List<Account> getAllAccounts() {
	        return repo.findAll(Sort.by("balance").descending());
	    }

	    // findById
	    @Override
	    public Account getAccountById(Long id) {
	        return repo.findById(id).orElse(null);
	    }

	    // GreaterThan
	    @Override
	    public List<Account> getBalanceGreaterThan(double bal) {
	        return repo.findByBalanceGreaterThan(bal);
	    }

	    // LessThan
	    @Override
	    public List<Account> getBalanceLessThan(double bal) {
	        return repo.findByBalanceLessThan(bal);
	    }
	
}
