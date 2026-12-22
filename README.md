# Digital Banking System

A Spring Boot-based Digital Banking System that provides REST APIs for customer authentication and banking operations.

## Features

- Customer Registration and Login
- JWT-based Authentication
- Secure REST APIs
- Account Creation
- View Customer Accounts
- Account Details
- Balance Inquiry
- Role-Based Authorization

## Tech Stack

- **Language:** Java
- **Backend:** Spring Boot
- **Security:** Spring Security, JWT
- **ORM:** Spring Data JPA, Hibernate
- **Database:** MySQL
- **Build Tool:** Maven
- **API Testing:** Postman
- **Version Control:** Git and GitHub

## Project Structure

```text
src/main/java/org/deepak/banking/
├── config/
├── controller/
├── dto/
├── entity/
├── exception/
├── mapper/
├── repository/
├── security/
├── service/
│   └── impl/
└── util/
```

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a customer |
| POST | `/api/auth/login` | Login customer |

### Accounts

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/accounts` | Create account |
| GET | `/api/accounts` | Get logged-in customer's accounts |
| GET | `/api/accounts/{accountNumber}` | Get account details |
| GET | `/api/accounts/{accountNumber}/balance` | Get account balance |

## Sample API Requests

### Register Customer

```json
{
  "fullName": "Deepak Kumar",
  "email": "deepak@gmail.com",
  "password": "Deepak@123",
  "phone": "9876543210"
}
```

### Login

```json
{
  "email": "deepak@gmail.com",
  "password": "Deepak@123"
}
```

### Create Account

```json
{
  "accountType": "SAVINGS",
  "initialDeposit": 5000.00
}
```

## Running the Project

1. Clone the repository:

```bash
git clone https://github.com/deepakkumar-javadev/Digital-Banking-System.git
```

2. Open the project in IntelliJ IDEA.

3. Configure your MySQL database and application properties.

4. Configure database credentials and JWT secret using environment variables.

5. Run the Spring Boot main application class.

6. Test the APIs using Postman.

## Security

- JWT-based authentication.
- Password encryption using Spring Security.
- Role-based access control.
- Customer-specific account access.

## Author

**Deepak Kumar**

GitHub: [deepakkumar-javadev](https://github.com/deepakkumar-javadev)
