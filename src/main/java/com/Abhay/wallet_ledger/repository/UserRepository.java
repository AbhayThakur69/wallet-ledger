package com.Abhay.wallet_ledger.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Abhay.wallet_ledger.userEntity.User;


public interface UserRepository extends JpaRepository<User, Long>{
	
 Optional<User> findByEmail(String email);
 
 boolean existsByEmail(String email);
}
