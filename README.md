# Wallet Ledger API

An idempotent payment ledger and digital wallet REST API built with **Java**, **Spring Boot**, **Spring Data JPA (Hibernate)**, and **MySQL**. Designed to handle concurrent transfers safely while maintaining strict transactional integrity.

## Key Features

- **Atomic Transfers (`@Transactional`):** Ensures debit and credit operations either both succeed or roll back completely—no partial updates.
- **Optimistic Locking (`@Version`):** Prevents race conditions and lost updates when multiple requests hit the same wallet concurrently.
- **Idempotency Support:** Prevents duplicate transactions from accidental retries or double-clicks.
- **Clean DTO Architecture:** Uses Java `record` DTOs (`WalletResponse`, `TransactionResponse`, `ErrorResponse`) to separate API contracts from JPA entities.
- **Global Exception Handling (`@RestControllerAdvice`):** Returns consistent, structured error responses for insufficient balance, missing resources, duplicate transactions, and invalid arguments.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot, Spring Data JPA (Hibernate)
- **Database:** MySQL
- **Build Tool:** Maven
- **Testing:** Postman

## Project Structure

```text
src/main/java/com/Abhay/wallet_ledger/
├── Controller/       # REST API endpoints (WalletController)
├── Service/          # Business logic & transaction management (WalletService)
├── repository/       # Spring Data JPA repositories
├── userEntity/       # JPA entities (User, Wallet, Transaction)
├── dto/              # Request DTOs (CreateUserRequest, TransferRequest)
├── ResponseDTO/      # Java Record response DTOs
└── Exception/        # Custom exceptions & GlobalExceptionHandler
```

## Getting Started (Local Setup)

### 1. Prerequisites
- JDK 17+
- Maven (or use the included `./mvnw` wrapper)
- MySQL Server running locally

### 2. Environment Variables
Database credentials are intentionally excluded from version control. Set the following environment variables before running the app:

- `DB_USERNAME`: Your MySQL username
- `DB_PASSWORD`: Your MySQL password

*(In **Eclipse**: go to **Run As → Run Configurations... → Environment** and add `DB_USERNAME` and `DB_PASSWORD`.)*

### 3. Run the Application
```bash
git clone https://github.com/AbhayThakur69/wallet-ledger.git
cd wallet-ledger
./mvnw spring-boot:run
```





