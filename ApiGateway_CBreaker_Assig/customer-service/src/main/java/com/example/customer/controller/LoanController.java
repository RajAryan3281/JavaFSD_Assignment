package com.example.customer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.customer.dto.LoanRequestDTO;
import com.example.customer.dto.LoanResponseDTO;
import com.example.customer.service.LoanService;
import com.example.customer.entity.Loan;

@RestController
@RequestMapping("/loans")
public class LoanController {

    @Autowired
    private LoanService service;

    // APPLY LOAN API
    @PostMapping("/apply")
    public LoanResponseDTO applyLoan(@RequestBody LoanRequestDTO request) {
        return service.applyLoan(request);
    }
    

     //GET APPROVED LOANS
     @GetMapping("/approved")
     public List<Loan> getApprovedLoans() {
         return service.getApprovedLoans();
     }

     //GET REJECTED LOANS
     @GetMapping("/rejected")
     public List<Loan> getRejectedLoans() {
         return service.getRejectedLoans();
     }


}
