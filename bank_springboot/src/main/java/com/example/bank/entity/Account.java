package com.example.bank.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String type;
	private double balance;

	// ✅ OneToOne (inverse side)
	@OneToOne(mappedBy = "account")
	@JsonIgnore
	private Customer customer;

	// ✅ ManyToMany with Transaction

	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(
			name = "account_transaction", 
			joinColumns = @JoinColumn(name = "account_id"), 
			inverseJoinColumns = @JoinColumn(name = "transaction_id")
			)
	private List<Transaction> transactions;

}
	
/*@Entity
public class Account {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String type;
private double balance;
	
	

	public Account() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}*/
