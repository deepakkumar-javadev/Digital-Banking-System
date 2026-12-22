# Digital Banking System

A secure RESTful Digital Banking System developed using Java and Spring Boot. This backend application provides essential banking operations such as customer registration, authentication, bank account management, deposits, withdrawals, fund transfers, beneficiary management, and transaction history.

The application follows a layered architecture and uses Spring Security with JWT-based authentication to secure banking operations and ensure customer-specific resource access.

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Features](#2-features)
3. [Technology Stack](#3-technology-stack)
4. [Application Architecture](#4-application-architecture)
5. [Project Structure](#5-project-structure)
6. [Database Entities and Enums](#6-database-entities-and-enums)
7. [REST API Documentation](#7-rest-api-documentation)
8. [Authentication and Authorization](#8-authentication-and-authorization)
9. [DTO Validation](#9-dto-validation)
10. [Installation and Setup](#10-installation-and-setup)
11. [API Testing with Postman](#11-api-testing-with-postman)
12. [Future Enhancements](#12-future-enhancements)
13. [Author](#13-author)

---

## 1. Project Overview

The Digital Banking System is a backend application that simulates common digital banking operations through REST APIs.

Customers can register, log in securely, create bank accounts, check balances, deposit money, withdraw funds, transfer money, manage beneficiaries, and view transaction history.

The application uses Spring Boot for backend development, Spring Data JPA and Hibernate for database interaction, MySQL for persistent storage, and Spring Security with JWT for authentication and authorization.

## 2. Features

### Customer Authentication
- Customer registration and login.
- Password encryption using Spring Security.
- JWT token generation and validation.
- Secure access to protected APIs.

### Account Management
- Create new bank accounts.
- Automatically generate unique account numbers.
- Support Savings and Current account types.
- View all accounts belonging to the authenticated customer.
- Retrieve account details.
- Check account balance.
- Verify account ownership.

### Beneficiary Management
- Add a new beneficiary.
- View all beneficiaries.
- Delete an existing beneficiary.
- Associate beneficiaries with authenticated customers.

### Transaction Management
- Deposit money into an account.
- Withdraw money from an account.
- Transfer money between accounts.
- Generate unique transaction references.
- Maintain transaction records.
- View account transaction history.
- Paginated transaction history.

### Security
- JWT-based authentication.
- Spring Security integration.
- Customer and Admin roles.
- Customer-specific resource access.
- Password hashing.
- Request validation.

---

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming language |
| Spring Boot | Application development |
| Spring Web | REST API development |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| Spring Data JPA | Database interaction |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Maven | Build and dependency management |
| Lombok | Reduces boilerplate code |
| Java Bean Validation | Request validation |
| Postman | API testing |
| Git | Version control |
| GitHub | Source code management |
| IntelliJ IDEA | Development environment |

---

## 4. Application Architecture

The application follows a layered architecture that separates API handling, business logic, database operations, and security responsibilities.

```text
                Client / Postman
                       |
                       v
                REST Controllers
                       |
                       v
                  Service Layer
                       |
                       v
                Repository Layer
                       |
                       v
                 MySQL Database
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Service | Implements business logic |
| Repository | Performs database operations |
| Entity | Represents database tables |
| DTO | Transfers request and response data |
| Mapper | Converts entities into DTOs |
| Security | Handles JWT authentication and authorization |
| Config | Contains application configuration |
| Exception | Handles application exceptions |
| Util | Contains reusable utility components |

---

## 5. Project Structure

```text
src/main/java/org/deepak/banking/
│
├── config/
│   └── SecurityConfig.java
│
├── controller/
│   ├── AuthController.java
│   ├── AccountController.java
│   ├── BeneficiaryController.java
│   └── TransactionController.java
│
├── dto/
│   ├── AccountRequest.java
│   ├── AccountResponse.java
│   ├── AmountRequest.java
│   ├── ApiError.java
│   ├── AuthResponse.java
│   ├── BalanceResponse.java
│   ├── BeneficiaryRequest.java
│   ├── BeneficiaryResponse.java
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   ├── TransactionResponse.java
│   └── TransferRequest.java
│
├── entity/
│
├── exception/
│
├── mapper/
│
├── repository/
│
├── security/
│
├── service/
│   └── impl/
│
└── util/
```

---

## 6. Database Entities and Enums

The application uses MySQL with Spring Data JPA and Hibernate.

### Main Entities

| Entity | Description |
|---|---|
| Customer | Stores customer information |
| Account | Stores bank account details and balance |
| Transaction | Stores deposit, withdrawal, and transfer records |
| Beneficiary | Stores beneficiary information |

### Enum Definitions

The application uses Java enums to represent predefined account types, account statuses, user roles, and transaction information.

**AccountType**

```java
public enum AccountType {
    SAVINGS,
    CURRENT
}
```

**AccountStatus**

```java
public enum AccountStatus {
    ACTIVE,
    FROZEN,
    CLOSED
}
```

**Role**

```java
public enum Role {
    CUSTOMER,
    ADMIN
}
```

**TransactionType**

```java
public enum TransactionType {
    DEPOSIT,
    WITHDRAWAL,
    TRANSFER
}
```

**TransactionStatus**

```java
public enum TransactionStatus {
    SUCCESS,
    FAILED
}
```

### Enum Reference

| Enum | Allowed Values | Purpose |
|---|---|---|
| AccountType | `SAVINGS`, `CURRENT` | Defines the type of bank account |
| AccountStatus | `ACTIVE`, `FROZEN`, `CLOSED` | Represents account status |
| Role | `CUSTOMER`, `ADMIN` | Defines user roles |
| TransactionType | `DEPOSIT`, `WITHDRAWAL`, `TRANSFER` | Identifies transaction type |
| TransactionStatus | `SUCCESS`, `FAILED` | Represents transaction result |

---

# 7. REST API Documentation

## Base URL

```http
http://localhost:8080
```

**Content-Type:** `application/json`

Registration and login are public endpoints. Other endpoints require a valid JWT Bearer token, subject to the application's Spring Security configuration.

## 7.1 Authentication APIs

| Method | Endpoint | Description | Status |
|---|---|---|---|
| POST | `/api/auth/register` | Register a new customer | 201 Created |
| POST | `/api/auth/login` | Authenticate customer | 200 OK |

### 1. Register Customer

**Endpoint**

```http
POST /api/auth/register
```

**Request Body**

```json
{
  "fullName": "Deepak Kumar",
  "email": "deepak@gmail.com",
  "password": "Deepak@123",
  "phone": "9876543210"
}
```

**Validation Rules**

- `fullName`: Required.
- `email`: Required and must have a valid email format.
- `password`: Required and minimum 8 characters.
- `phone`: Optional, but if provided must contain exactly 10 digits.

**Expected Response: 201 Created**

```json
{
  "token": "<jwt-token>",
  "tokenType": "Bearer",
  "email": "deepak@gmail.com"
}
```

### 2. Customer Login

**Endpoint**

```http
POST /api/auth/login
```

**Request Body**

```json
{
  "email": "deepak@gmail.com",
  "password": "Deepak@123"
}
```

**Validation Rules**

- `email`: Required and valid email format.
- `password`: Required.

**Expected Response: 200 OK**

```json
{
  "token": "<jwt-token>",
  "tokenType": "Bearer",
  "email": "deepak@gmail.com"
}
```

---

## 7.2 Account APIs

| Method | Endpoint | Description | Status |
|---|---|---|---|
| POST | `/api/accounts` | Create a bank account | 201 Created |
| GET | `/api/accounts` | Get all accounts of logged-in customer | 200 OK |
| GET | `/api/accounts/{accountNumber}` | Get account details | 200 OK |
| GET | `/api/accounts/{accountNumber}/balance` | Check account balance | 200 OK |

### 1. Create Bank Account

**Endpoint**

```http
POST /api/accounts
```

**Request Body**

```json
{
  "accountType": "SAVINGS",
  "initialDeposit": 5000.00
}
```

**Supported Account Types**

- `SAVINGS`
- `CURRENT`

**Validation Rules**

- `accountType`: Required.
- `initialDeposit`: Optional; minimum allowed value is 0.0.

**Expected Response: 201 Created**

```json
{
  "accountNumber": "100000000001",
  "accountType": "SAVINGS",
  "balance": 5000.00,
  "status": "ACTIVE",
  "createdAt": "2026-12-22T10:30:00"
}
```

The account number is generated by the backend. The authenticated customer's email is obtained through Spring Security's `Authentication` object.

### 2. Get My Accounts

**Endpoint**

```http
GET /api/accounts
```

Returns all bank accounts belonging to the authenticated customer.

**Expected Response: 200 OK**

```json
[
  {
    "accountNumber": "100000000001",
    "accountType": "SAVINGS",
    "balance": 5000.00,
    "status": "ACTIVE",
    "createdAt": "2026-12-22T10:30:00"
  }
]
```

### 3. Get Account Details

**Endpoint**

```http
GET /api/accounts/{accountNumber}
```

**Example**

```http
GET /api/accounts/100000000001
```

Returns account details after verifying account ownership.

**Expected Response: 200 OK**

```json
{
  "accountNumber": "100000000001",
  "accountType": "SAVINGS",
  "balance": 5000.00,
  "status": "ACTIVE",
  "createdAt": "2026-12-22T10:30:00"
}
```

### 4. Check Account Balance

**Endpoint**

```http
GET /api/accounts/{accountNumber}/balance
```

**Example**

```http
GET /api/accounts/100000000001/balance
```

**Expected Response: 200 OK**

```json
{
  "accountNumber": "100000000001",
  "balance": 5000.00
}
```

---

## 7.3 Beneficiary APIs

| Method | Endpoint | Description | Status |
|---|---|---|---|
| POST | `/api/beneficiaries` | Add a beneficiary | 201 Created |
| GET | `/api/beneficiaries` | Get all beneficiaries | 200 OK |
| DELETE | `/api/beneficiaries/{id}` | Delete a beneficiary | 204 No Content |

### 1. Add Beneficiary

**Endpoint**

```http
POST /api/beneficiaries
```

**Request Body**

```json
{
  "beneficiaryName": "Rahul Sharma",
  "beneficiaryAccountNumber": "200000000001"
}
```

**Validation Rules**

- `beneficiaryName`: Required and cannot be blank.
- `beneficiaryAccountNumber`: Required and cannot be blank.

**Expected Response: 201 Created**

```json
{
  "id": 1,
  "beneficiaryName": "Rahul Sharma",
  "beneficiaryAccountNumber": "200000000001",
  "createdAt": "2026-12-22T11:00:00"
}
```

### 2. Get All Beneficiaries

**Endpoint**

```http
GET /api/beneficiaries
```

Returns the beneficiaries associated with the authenticated customer.

**Expected Response: 200 OK**

```json
[
  {
    "id": 1,
    "beneficiaryName": "Rahul Sharma",
    "beneficiaryAccountNumber": "200000000001",
    "createdAt": "2026-12-22T11:00:00"
  }
]
```

### 3. Delete Beneficiary

**Endpoint**

```http
DELETE /api/beneficiaries/{id}
```

**Example**

```http
DELETE /api/beneficiaries/1
```

Deletes the beneficiary after checking customer ownership.

**Expected Response: 204 No Content**

---

## 7.4 Transaction APIs

| Method | Endpoint | Description | Status |
|---|---|---|---|
| POST | `/api/transactions/deposit` | Deposit money | 200 OK |
| POST | `/api/transactions/withdraw` | Withdraw money | 200 OK |
| POST | `/api/transactions/transfer` | Transfer funds | 200 OK |
| GET | `/api/accounts/{accountNumber}/transactions` | Get transaction history | 200 OK |

### 1. Deposit Money

**Endpoint**

```http
POST /api/transactions/deposit
```

**Request Body**

```json
{
  "accountNumber": "100000000001",
  "amount": 2000.00,
  "description": "Monthly deposit"
}
```

**Validation Rules**

- `accountNumber`: Required and cannot be blank.
- `amount`: Required and minimum 0.01.
- `amount`: Maximum 13 integer digits and 2 decimal places.
- `description`: Optional.

**Expected Response: 200 OK**

```json
{
  "transactionRef": "<transaction-reference>",
  "type": "DEPOSIT",
  "status": "SUCCESS",
  "amount": 2000.00,
  "fromAccountNumber": null,
  "toAccountNumber": "100000000001",
  "description": "Monthly deposit",
  "createdAt": "2026-12-22T12:00:00"
}
```

### 2. Withdraw Money

**Endpoint**

```http
POST /api/transactions/withdraw
```

**Request Body**

```json
{
  "accountNumber": "100000000001",
  "amount": 1000.00,
  "description": "Cash withdrawal"
}
```

**Expected Response: 200 OK**

```json
{
  "transactionRef": "<transaction-reference>",
  "type": "WITHDRAWAL",
  "status": "SUCCESS",
  "amount": 1000.00,
  "fromAccountNumber": "100000000001",
  "toAccountNumber": null,
  "description": "Cash withdrawal",
  "createdAt": "2026-12-22T12:15:00"
}
```

### 3. Transfer Money

**Endpoint**

```http
POST /api/transactions/transfer
```

**Request Body**

```json
{
  "fromAccountNumber": "100000000001",
  "toAccountNumber": "200000000001",
  "amount": 1500.00,
  "description": "Personal fund transfer"
}
```

**Validation Rules**

- `fromAccountNumber`: Required.
- `toAccountNumber`: Required.
- `amount`: Required and minimum 0.01.
- `amount`: Maximum 13 integer digits and 2 decimal places.
- `description`: Optional.

**Expected Response: 200 OK**

```json
{
  "transactionRef": "<transaction-reference>",
  "type": "TRANSFER",
  "status": "SUCCESS",
  "amount": 1500.00,
  "fromAccountNumber": "100000000001",
  "toAccountNumber": "200000000001",
  "description": "Personal fund transfer",
  "createdAt": "2026-12-22T12:30:00"
}
```

### 4. Get Transaction History

**Endpoint**

```http
GET /api/accounts/{accountNumber}/transactions
```

**Example**

```http
GET /api/accounts/100000000001/transactions?page=0&size=10
```

**Query Parameters**

| Parameter | Default Value | Description |
|---|---|---|
| page | 0 | Page number, starting from zero |
| size | 10 | Number of records per page; maximum 100 |

**Expected Response: 200 OK**

Returns a paginated Spring Data `Page<TransactionResponse>` containing transaction records and pagination metadata.

Example transaction record:

```json
{
  "transactionRef": "<transaction-reference>",
  "type": "DEPOSIT",
  "status": "SUCCESS",
  "amount": 2000.00,
  "fromAccountNumber": null,
  "toAccountNumber": "100000000001",
  "description": "Monthly deposit",
  "createdAt": "2026-12-22T12:00:00"
}
```

---

## 8. Authentication and Authorization

The application uses Spring Security and JWT for secure API access.

### JWT Authentication Flow

1. Customer registers through the registration API.
2. Customer logs in using email and password.
3. Backend authenticates the credentials.
4. A JWT token is generated and returned.
5. Client sends the JWT token with protected API requests.
6. JWT authentication filter validates the token.
7. Authenticated user's email is extracted from the token.
8. Spring Security stores authentication in the SecurityContext.
9. Controllers use `Authentication.getName()` to identify the logged-in customer.
10. Service layer verifies customer ownership before performing account operations.

### Authorization Header

```http
Authorization: Bearer <your-jwt-token>
```

### Supported Roles

- `CUSTOMER`
- `ADMIN`

Role-based permissions depend on the configured Spring Security rules.

---

## 9. DTO Validation

The application uses Java Bean Validation annotations to validate incoming requests.

| Annotation | Purpose |
|---|---|
| `@NotNull` | Value must not be null |
| `@NotBlank` | String cannot be null, empty, or whitespace |
| `@Email` | Validates email format |
| `@Size` | Validates string length |
| `@Pattern` | Validates a value against a regular expression |
| `@DecimalMin` | Validates minimum decimal value |
| `@Digits` | Restricts integer and fractional digits |
| `@Valid` | Triggers DTO validation |

### Error Response DTO

The `ApiError` DTO contains:

- `timestamp`
- `status`
- `error`
- `message`
- `validationErrors`

The actual error response depends on the application's exception handling implementation.

---

## 10. Installation and Setup

### Prerequisites

- Java JDK
- Maven
- MySQL Server
- IntelliJ IDEA
- Postman
- Git

### Step 1: Clone Repository

```bash
git clone https://github.com/deepakkumar-javadev/Digital-Banking-System.git
```

### Step 2: Open Project

Open the cloned project in IntelliJ IDEA.

### Step 3: Create MySQL Database

```sql
CREATE DATABASE digital_banking;
```

Use the database name configured in your application properties.

### Step 4: Configure Environment Variables

Configure database credentials and JWT secret.

```text
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_generated_base64_secret
```

Never commit real database passwords or JWT secrets to GitHub.

### Step 5: Build Application

Windows:

```bash
mvnw.cmd clean install
```

Linux/macOS:

```bash
./mvnw clean install
```

### Step 6: Run Application

Run the main Spring Boot application class from IntelliJ IDEA.

Default application URL:

```text
http://localhost:8080
```

---

## 11. API Testing with Postman

Recommended testing sequence:

| Step | Operation | Endpoint |
|---|---|---|
| 1 | Register customer | `POST /api/auth/register` |
| 2 | Login customer | `POST /api/auth/login` |
| 3 | Create account | `POST /api/accounts` |
| 4 | Get customer accounts | `GET /api/accounts` |
| 5 | Get account details | `GET /api/accounts/{accountNumber}` |
| 6 | Check balance | `GET /api/accounts/{accountNumber}/balance` |
| 7 | Add beneficiary | `POST /api/beneficiaries` |
| 8 | Get beneficiaries | `GET /api/beneficiaries` |
| 9 | Delete beneficiary | `DELETE /api/beneficiaries/{id}` |
| 10 | Deposit money | `POST /api/transactions/deposit` |
| 11 | Withdraw money | `POST /api/transactions/withdraw` |
| 12 | Transfer money | `POST /api/transactions/transfer` |
| 13 | Get transaction history | `GET /api/accounts/{accountNumber}/transactions` |

For protected APIs, select **Authorization → Bearer Token** in Postman and provide the JWT returned by the login API.

---

## 12. Future Enhancements

- Swagger / OpenAPI documentation.
- Email and SMS transaction notifications.
- Downloadable account statements.
- Admin dashboard.
- Scheduled transactions.
- Improved audit logging.
- Unit and integration testing.
- Docker-based deployment.
- Rate limiting and enhanced security monitoring.

---

## 13. Author

**Deepak Kumar**

GitHub: [deepakkumar-javadev](https://github.com/deepakkumar-javadev)

**Project Repository:** [Digital Banking System](https://github.com/deepakkumar-javadev/Digital-Banking-System)

If you find this project useful, feel free to explore the repository and share your feedback.
