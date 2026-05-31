package com.example.bank.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bank.entity.Customer;
import java.util.List;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
	List<Customer> findByCity(String city);

	List<Customer> findByNameLike(String name);
}