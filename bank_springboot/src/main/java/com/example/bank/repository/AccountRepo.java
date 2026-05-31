package com.example.bank.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bank.entity.Account;
import java.util.List;

public interface AccountRepo extends JpaRepository<Account, Long> {
	List<Account> findByBalanceGreaterThan(double bal);

	List<Account> findByBalanceLessThan(double bal);
}