package com.example.bank.service;


import com.example.bank.entity.Loan;
import com.example.bank.repository.LoanRepo;
import com.example.bank.service.LoanService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {

	    @Autowired
	    private LoanRepo repo;

	    // INSERT
	    public Loan saveLoan(Loan loan) {
	        return repo.save(loan);
	    }

	    // UPDATE
	    public Loan updateLoan(Loan loan) {
	        return repo.save(loan);
	    }

	    // DELETE
	    public void deleteLoan(Long id) {
	        repo.deleteById(id);
	    }

	    // findAll (sorted)
	    public List<Loan> getAllLoans() {
	        return repo.findAll(Sort.by("amount").descending());
	    }

	    // findById
	    public Loan getLoanById(Long id) {
	        return repo.findById(id).orElse(null);
	    }

	    // GreaterThan
	    public List<Loan> getLoansGreaterThan(double amount) {
	        return repo.findByAmountGreaterThan(amount);
	    }

	    // LessThan
	    public List<Loan> getLoansLessThan(double amount) {
	        return repo.findByAmountLessThan(amount);
	    }
	

}
