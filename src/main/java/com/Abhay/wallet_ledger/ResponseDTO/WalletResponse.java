package com.Abhay.wallet_ledger.ResponseDTO;

import java.math.BigDecimal;

public record WalletResponse(
		Long id,
		String fullName,
		String email,
		BigDecimal balance)
{}
