package com.example.bank.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Schema(description = "Customer Name", example = "Aryan")
	private String name;

	@Schema(description = "Customer City", example = "Bangalore")
	private String city;

	// ✅ OneToOne mapping with Account
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "account_id")
	private Account account;

	// ✅ OneToMany mapping with Loan
	@OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
	@JsonIgnore // Prevent infinite loop
	private List<Loan> loans;

}

    

/*
 * @Entity public class Customer {
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id; private
 * String name; private String city;
 * 
 * public Customer() { }
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getCity() { return city; }
 * 
 * public void setCity(String city) { this.city = city; } }
 */