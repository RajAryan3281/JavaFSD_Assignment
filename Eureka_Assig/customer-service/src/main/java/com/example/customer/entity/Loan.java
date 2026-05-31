package com.example.customer.entity;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Loan {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private double amount;
	private String status;

	// ✅ ManyToOne mapping
	@ManyToOne
	@JoinColumn(name = "customer_id")
	@JsonIgnoreProperties("loans")
	private Customer customer;

}
