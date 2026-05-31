package com.example.customer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.customer.dto.LoanRequestDTO;
import com.example.customer.dto.LoanResponseDTO;
import com.example.customer.entity.Loan;
import com.example.customer.entity.Customer;
import com.example.customer.repository.LoanRepo;
import com.example.customer.repository.CustomerRepo;

@Service
public class LoanService {

	@Autowired
	private LoanRepo loanRepo;
	
	@Autowired
	private CustomerRepo customerRepo;

	//APPLY LOAN
	public LoanResponseDTO applyLoan(LoanRequestDTO request) {

		double salary = request.getSalary();
		double amount = request.getAmount();

		String status;

		//YOUR BUSINESS LOGIC
		if (salary <= 30000 && amount <= 50000) {
			status = "APPROVED";
		} else if (salary > 30000 && amount <= 100000) {
			status = "APPROVED";
		} else {
			status = "REJECTED";
		}
		

		Customer customer = customerRepo.findById(request.getCustomerId()).orElse(null);


		//Save in DB
		Loan loan = new Loan();
		loan.setAmount(amount);
		loan.setStatus(status);
		loan.setCustomer(customer);

		Loan savedLoan = loanRepo.save(loan);

		// Return response
		return new LoanResponseDTO(savedLoan.getId(), request.getName(), savedLoan.getAmount(), savedLoan.getStatus());
	}

	public List<Loan> getApprovedLoans() {
		// TODO Auto-generated method stub
		return loanRepo.findByStatus("APPROVED");
	}
	
	public List<Loan> getRejectedLoans() {
		// TODO Auto-generated method stub
		return loanRepo.findByStatus("REJECTED");
	}

}
