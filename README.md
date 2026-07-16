# 📚 Library Management System

A console-based Library Management System developed in **Java**, applying Object-Oriented Programming principles, layered architecture, collections, interfaces, exception handling, file manipulation, and clean code practices.

This project was created as a study case to consolidate core Java concepts before moving on to Spring Boot development.

---

## Features

- Register book loans
- Register magazine loans
- Search loan by ID
- List all loans sorted by ID
- Calculate individual late fees
- Generate total fines report
- Import loans from CSV files
- Custom exception handling
- Automatic sorting using `Comparable`

---

## Technologies

- Java 21+
- Object-Oriented Programming (OOP)
- Collections Framework
- Interfaces & Default Methods
- Comparable
- Enums
- Custom Exceptions
- File I/O (`BufferedReader`)
- CSV Processing
- Layered Architecture

---

## Project Structure

```
src
├── application
│   └── Program.java
│
├── entities
│   ├── AbstractLoan.java
│   ├── BookLoan.java
│   ├── MagazineLoan.java
│   ├── MaterialType.java
│   └── FineCalculator.java
│
├── repository
│   ├── LoanRepository.java
│   └── InMemoryLoanRepository.java
│
├── service
│   └── LoanService.java
│
└── exceptions
    ├── LoanAlreadyExistsException.java
    └── LoanNotFoundException.java
```

---

## Design Principles

The application follows a layered architecture where each layer has a single responsibility.

### Application

Responsible for user interaction, menu navigation and input/output.

### Service

Contains all business rules, validations, calculations and CSV processing.

### Repository

Responsible for data persistence using an in-memory collection.

### Entities

Represents the domain model and business objects.

---

## Object-Oriented Concepts Applied

- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Interfaces
- Method Overriding
- Comparable
- Default Methods

---

## CSV Import

The system supports importing loans from a CSV file.

Example:

```csv
id,userName,materialType,dueDate,returnDate
1,Kayk,BOOK,10/07/2026,15/07/2026
2,Eduarda,MAGAZINE,12/07/2026,12/07/2026
3,Maria,BOOK,05/07/2026,08/07/2026
```

---

## Console Menu

```text
========== LIBRARY MANAGEMENT SYSTEM ==========

1 - Register Book Loan
2 - Register Magazine Loan
3 - Find Loan by ID
4 - List All Loans
5 - Total Fines Report
6 - Import CSV
0 - Exit

===============================================
```

---

## Main Business Rules

- Loan IDs must be unique.
- Return dates cannot be earlier than due dates.
- Late fees are calculated according to the loan type.
- Loans are automatically sorted using `Comparable`.
- Invalid operations throw custom exceptions.

---

## Learning Objectives

This project was developed to strengthen knowledge of:

- Java syntax
- Object-Oriented Programming
- Collections Framework
- Layered Architecture
- Interfaces
- Exception Handling
- File Manipulation
- Clean Code principles

before moving to backend development with **Spring Boot**.

---

## Future Improvements

- Spring Boot REST API
- Database integration (PostgreSQL)
- JPA / Hibernate
- Unit tests with JUnit
- Dependency Injection
- Docker support
- Authentication
- Logging

---

## Author

**Kayk Magalhães**

Java Backend Developer (in progress)

LinkedIn: www.linkedin.com/in/kayk-magalhães
