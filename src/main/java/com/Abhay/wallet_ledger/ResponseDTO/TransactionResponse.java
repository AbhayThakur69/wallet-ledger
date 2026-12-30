package com.Abhay.wallet_ledger.ResponseDTO;

import java.math.BigDecimal;
import java.time.Instant;

public record TransactionResponse(
		Long id, 
		String idempotencyKey,
		Long senderWalletid,
		Long receiverWalletId,
		BigDecimal amount,
		String status,
		Instant createdAt)
{}
