package com.Abhay.wallet_ledger.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Abhay.wallet_ledger.userEntity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{

	Optional<Transaction>findByIdempotencyKey(String idempotencyKey);
	
	List<Transaction> findBySenderWalletIdOrReceiverWalletId(Long senderId, Long receiverId);
}
