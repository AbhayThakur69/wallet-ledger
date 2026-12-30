package com.Abhay.wallet_ledger.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.Transactional;

import com.Abhay.wallet_ledger.Exception.DuplicateTransactionException;
import com.Abhay.wallet_ledger.Exception.InsufficientBalanceException;
import com.Abhay.wallet_ledger.Exception.ResourceNotFoundException;
import com.Abhay.wallet_ledger.ResponseDTO.TransactionResponse;
import com.Abhay.wallet_ledger.ResponseDTO.WalletResponse;
import com.Abhay.wallet_ledger.dto.CreateUserRequest;
import com.Abhay.wallet_ledger.dto.TransferRequest;
import com.Abhay.wallet_ledger.repository.TransactionRepository;
import com.Abhay.wallet_ledger.repository.UserRepository;
import com.Abhay.wallet_ledger.repository.WalletRepository;
import com.Abhay.wallet_ledger.userEntity.Transaction;
//import com.Abhay.wallet_ledger.userEntity.Transaction;
import com.Abhay.wallet_ledger.userEntity.User;
import com.Abhay.wallet_ledger.userEntity.Wallet;

import java.math.*;
import java.util.Optional;

@Service
public class WalletService { 

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	WalletRepository walletRepository;
	
	@Autowired
	TransactionRepository transactionRepository;
	
//1	Called by WalletController.createUser()
	@Transactional
	public WalletResponse createUserWallet(CreateUserRequest request) {
		if (userRepository.existsByEmail(request.email())) {
			throw new DuplicateTransactionException("Email already registered: " + request.email());
		}
		
		User newUser = new User(request.fullName(), request.email(), request.password());
		User savedUser = userRepository.save(newUser);
		
		BigDecimal startingBalance = request.initialBalance() != null
                ? request.initialBalance()
                : BigDecimal.ZERO;
		
		Wallet newWallet = new Wallet(savedUser, startingBalance, "INR");
		
        Wallet savedWallet =  walletRepository.save(newWallet);
        return new WalletResponse(
        		savedWallet.getId(),
        	    savedUser.getFullName(),
        	    savedUser.getEmail(),
        	    savedWallet.getBalance()
        	    );
	}
	
//2  Called by WalletController.getWallet()
	
	public Wallet getWalletById(Long walletId) {
		return walletRepository.findById(walletId).orElseThrow(() -> new ResourceNotFoundException("Wallet not found:" + walletId));
	}
	
	@Transactional(readOnly = true)
	public WalletResponse getWalletResponseById(Long walletId) {
	    Wallet wallet = getWalletById(walletId);
	    return new WalletResponse(
	            wallet.getId(),
	            wallet.getUser().getFullName(),
	            wallet.getUser().getEmail(),
	            wallet.getBalance()
	    );
	}

	
	
//3 called by WallterController.transfer()
	@Transactional
	public TransactionResponse transferMoney(TransferRequest request) {
		
//		Idempotency check: if this key was already processed, return the original transaction
		Optional<Transaction> existingTx = transactionRepository.findByIdempotencyKey(request.idempotencyKey());
			if(existingTx.isPresent()) {
				return toTransactionResponse(existingTx.get());
			}
			
			if (request.senderWalletId().equals(request.receiverWalletId())) {
				throw new IllegalArgumentException("Cannot transfer to the same wallet");
			}
			
			Wallet sender = getWalletById(request.senderWalletId());
			Wallet receiver = getWalletById(request.receiverWalletId());
			
			if (sender.getBalance().compareTo(request.amount()) < 0) {
				throw new InsufficientBalanceException("Insufficient Balance");
			}
			
			sender.setBalance(sender.getBalance().subtract(request.amount()));
			receiver.setBalance(receiver.getBalance().add(request.amount()));
			
			walletRepository.save(sender);
			walletRepository.save(receiver);
			
			Transaction tx = new Transaction(request.idempotencyKey(), 
					sender, 
					receiver, 
					request.amount(),
					Transaction.Status.Completed
					);
			Transaction savedTx = transactionRepository.save(tx);
			return toTransactionResponse(savedTx);
		}
	
	private TransactionResponse toTransactionResponse(Transaction tx) {
	    return new TransactionResponse(
	            tx.getId(),
	            tx.getIdempotencyKey(),
	            tx.getSenderWallet().getId(),
	            tx.getReceiverWallet().getId(),
	            tx.getAmount(),
	            tx.getStatus().name(),
	            tx.getCreatedAt()
	    );
	}

	}


























