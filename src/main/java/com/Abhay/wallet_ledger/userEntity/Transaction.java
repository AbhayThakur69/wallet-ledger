package com.Abhay.wallet_ledger.userEntity;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.*;


@Entity
@Table(name = "transactions")
public class Transaction {
	public enum Status {
		Pending, Completed, Failed
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 
	
	@Column(nullable = false, unique = true, length = 64)
	private String idempotencyKey;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "senderWalletId", nullable = false)
	private Wallet senderWallet;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "receiverWalletId", nullable = false)
	private Wallet receiverWallet;
	
	@Column(nullable = false, precision = 19, scale = 4)
	private BigDecimal amount;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Status status;
	
	@Column(insertable = false, updatable = false)
	private Instant createdAt;

	public Transaction() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Transaction(String idempotencyKey, Wallet senderWallet, Wallet receiverWallet, BigDecimal amount,
			Status status) {
		super();
		this.idempotencyKey = idempotencyKey;
		this.senderWallet = senderWallet;
		this.receiverWallet = receiverWallet;
		this.amount = amount;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getIdempotencyKey() {
		return idempotencyKey;
	}

	public void setIdempotencyKey(String idempotencyKey) {
		this.idempotencyKey = idempotencyKey;
	}

	public Wallet getSenderWallet() {
		return senderWallet;
	}

	public void setSenderWallet(Wallet senderWallet) {
		this.senderWallet = senderWallet;
	}

	public Wallet getReceiverWallet() {
		return receiverWallet;
	}

	public void setReceiverWallet(Wallet receiverWallet) {
		this.receiverWallet = receiverWallet;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
	
	

}
