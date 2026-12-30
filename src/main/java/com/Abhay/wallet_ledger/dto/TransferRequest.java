package com.Abhay.wallet_ledger.dto;

import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

public record TransferRequest (

	@NotBlank(message = "Idempotency key is required")
	String idempotencyKey,
	
	@NotNull(message = "Sender wallet ID is required")
	Long senderWalletId,
	
	@NotNull(message = "Receiver wallet ID is required")
	Long receiverWalletId,
	
	@NotNull(message = "Amount is required")
	@Positive(message = "Amount must be greater than zero")
	BigDecimal amount
){}
