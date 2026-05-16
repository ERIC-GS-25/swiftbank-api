# ⚡ SwiftBank — Banking REST API

> A production-style Banking API built with Java Spring Boot and a JavaScript frontend, developed as part of a full-stack portfolio project.

![Java](https://img.shields.io/badge/Java-25-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.14-brightgreen?style=flat-square)
![Status](https://img.shields.io/badge/Status-Active-blue?style=flat-square)

---

## 📌 Overview

SwiftBank is a RESTful Banking API that simulates core banking operations such as account creation, deposits, withdrawals, and balance inquiries. It features a clean dark-themed JavaScript frontend and a robust Java Spring Boot backend with global error handling.

---

## 🚀 Features

- ✅ Create and manage bank accounts
- ✅ Deposit and withdraw funds
- ✅ Real-time balance checking
- ✅ Global exception handling with meaningful error messages
- ✅ CORS-enabled for frontend integration
- ✅ Clean and responsive JavaScript UI

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 25 |
| Framework | Spring Boot 3.5.14 |
| Build Tool | Maven |
| Frontend | HTML5, CSS3, JavaScript (Fetch API) |
| API Style | RESTful |

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/accounts?name=John` | Create a new account |
| GET | `/accounts` | Get all accounts |
| GET | `/accounts/{id}` | Get account by ID |
| POST | `/accounts/{id}/deposit?amount=1000` | Deposit money |
| POST | `/accounts/{id}/withdraw?amount=500` | Withdraw money |
| GET | `/accounts/{id}/balance` | Check balance |

---

## ▶️ Getting Started

### Prerequisites
- Java 17 or above
- Maven (included via `mvnw`)

### Run the API
```bash
git clone https://github.com/ERIC-GS-25/swiftbank-api.git
cd swiftbank-api
.\mvnw.cmd spring-boot:run
```

### Run the Frontend
Open `index.html` directly in your browser. API runs on `http://localhost:8081`.

---

## 📂 Project Structure
src/
├── main/java/com/banking/bankingapi/
│   ├── Account.java
│   ├── AccountController.java
│   ├── AccountRepository.java
│   ├── GlobalExceptionHandler.java
│   └── BankingApiApplication.java
└── index.html
---

## 👨‍💻 Author

**Eric** — [GitHub](https://github.com/ERIC-GS-25)