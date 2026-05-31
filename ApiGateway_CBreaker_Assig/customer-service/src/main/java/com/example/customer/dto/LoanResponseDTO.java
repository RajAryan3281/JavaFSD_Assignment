package com.example.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoanResponseDTO {

	private Long id;
	private String name;
	private double amount;
	private String status;

}
