package com.example.bank.service;

import com.example.bank.entity.Account;
import java.util.List;


public interface AccountService {
	

// CRUD Operations
    Account saveAccount(Account account);      // INSERT
    Account updateAccount(Account account);    // UPDATE
    void deleteAccount(Long id);               // DELETE

    List<Account> getAllAccounts();           // findAll (sorted)
    Account getAccountById(Long id);          // findById

    // Finder Methods
    List<Account> getBalanceGreaterThan(double bal);
    List<Account> getBalanceLessThan(double bal);


}
