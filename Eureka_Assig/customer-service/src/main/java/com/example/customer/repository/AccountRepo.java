package com.example.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer.entity.Account;


public interface AccountRepo extends JpaRepository<Account, Long> {

}
