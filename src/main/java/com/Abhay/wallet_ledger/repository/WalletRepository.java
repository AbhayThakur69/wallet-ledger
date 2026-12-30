package com.Abhay.wallet_ledger.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Abhay.wallet_ledger.userEntity.Wallet;

public interface WalletRepository extends JpaRepository<Wallet, Long>{

	Optional<Wallet> findByUserId(Long userId);
}
