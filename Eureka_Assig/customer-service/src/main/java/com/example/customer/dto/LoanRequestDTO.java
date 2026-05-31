package com.example.customer.dto;

import lombok.Data;

@Data
public class LoanRequestDTO {
	
	private Long customerId;
	private String name;
	private double amount;
	private double salary;

}
