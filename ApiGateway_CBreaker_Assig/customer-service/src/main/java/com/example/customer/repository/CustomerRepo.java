package com.example.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer.entity.Customer;
import java.util.List;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
	
	List<Customer> findByCity(String city);

}
