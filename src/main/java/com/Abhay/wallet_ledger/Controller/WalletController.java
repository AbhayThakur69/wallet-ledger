package com.Abhay.wallet_ledger.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Abhay.wallet_ledger.ResponseDTO.TransactionResponse;
import com.Abhay.wallet_ledger.ResponseDTO.WalletResponse;
import com.Abhay.wallet_ledger.Service.WalletService;
import com.Abhay.wallet_ledger.dto.CreateUserRequest;
import com.Abhay.wallet_ledger.dto.TransferRequest;
import com.Abhay.wallet_ledger.userEntity.Transaction;
import com.Abhay.wallet_ledger.userEntity.Wallet;

import jakarta.validation.Valid;

@RestController
public class WalletController {
	
	@Autowired
	WalletService walletService;
	
//1	Create a new user and a wallet
	@PostMapping("/users")
	public ResponseEntity<WalletResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
		WalletResponse createdWallet = walletService.createUserWallet(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdWallet);
	} 

//2	Get wallet details by wallet id
	@GetMapping("/wallets/{id}")
	public ResponseEntity<WalletResponse> getWalletResponseById(@PathVariable Long id) {
		WalletResponse foundWallet = walletService.getWalletResponseById(id);
		return ResponseEntity.ok(foundWallet);
	}
	
	
//	Transfer money from one wallet to another
	@PostMapping("/transfers")
	public ResponseEntity<TransactionResponse> transfer(@Valid @RequestBody TransferRequest request) {
		TransactionResponse completedTx = walletService.transferMoney(request);
		return ResponseEntity.ok(completedTx);
	}
}