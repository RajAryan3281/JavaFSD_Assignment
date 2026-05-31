package com.example.bank.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;
    private String type;

    // ✅ ManyToMany inverse side
    @ManyToMany(mappedBy = "transactions")
    @JsonIgnore
    private List<Account> accounts;
}




/*
 * @Entity public class Transaction {
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id; private
 * double amount; private String type;
 * 
 * public Transaction() { }
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public double getAmount() { return amount; }
 * 
 * public void setAmount(double amount) { this.amount = amount; }
 * 
 * public String getType() { return type; }
 * 
 * public void setType(String type) { this.type = type; } }
 */