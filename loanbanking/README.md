# Loan Banking System - Core Java

A console-based Core Java application that validates customer information, checks loan eligibility, calculates interest rates based on CIBIL score, and demonstrates Object-Oriented Programming (OOP) concepts.

---

## Project Overview

The **Loan Banking System** is a console-based application developed using **Core Java**. The application validates customer details using regular expressions, verifies loan eligibility based on age, salary, and CIBIL score, calculates the applicable interest rate, and stores customer and address information.

This project demonstrates the implementation of Object-Oriented Programming (OOP) concepts including **interfaces, inheritance, encapsulation, composition (Has-A relationship), polymorphism, and method overriding**.

---

## Features

- Phone Number Validation
- Aadhaar Number Validation
- PAN Card Validation
- Customer Details Collection
- Address Management
- Loan Eligibility Verification
- Rate of Interest Calculation based on CIBIL Score
- Console-based User Interaction

---

## Loan Types Implemented

- Home Loan
- Personal Loan
- Car Loan
- Gold Loan

Each loan type has its own:

- Eligibility Criteria
- Minimum Salary Requirement
- Age Limit
- Interest Calculation Rules

---

## Technologies Used

- Java
- Core Java
- Eclipse IDE
- Object-Oriented Programming (OOP)
- Regular Expressions (Regex)
- Scanner Class

---

## OOP Concepts Used

- Interface
- Inheritance
- Encapsulation
- Abstraction
- Composition (Has-A Relationship)
- Method Overriding
- Runtime Polymorphism

---

## Project Structure

```text
LoanBankingProject
│
├── src
│   └── com.loanbankingsystem
│       ├── Loan.java
│       ├── LoanImp.java
│       ├── Customer.java
│       ├── Address.java
│       ├── HomeLoan.java
│       ├── PersonalLoan.java
│       ├── CarLoan.java
│       └── GoldLoan.java
│
└── README.md
```

---

## Validation Rules

### Phone Number

- Must contain exactly 10 digits
- First digit must be between 6 and 9

### Aadhaar Number

- Must contain exactly 12 digits

### PAN Card

Format:

- 5 Capital Letters
- 4 Digits
- 1 Capital Letter

Example:

```
ABCDE1234F
```

### Pincode

- Must contain exactly 6 digits

---

## Loan Processing Flow

1. Validate Phone Number
2. Validate Aadhaar Number
3. Validate PAN Card
4. Collect Customer Details
5. Verify Loan Eligibility
6. Calculate Interest Rate
7. Collect Customer Address
8. Display Customer Details

---

## Customer Information

The application collects the following customer details:

- Name
- Age
- Monthly Salary
- CIBIL Score

### Address Details

- Plot Number
- Street
- City
- District
- State
- Country
- Pincode

---

## Sample Output

```text
******** Welcome to RMR Bank for Home Loan ********

Enter Your Name:
Reshma

Enter your Phone Number:
9849862780

Enter your Aadhaar Number:
984949988800

Enter your PAN Card Number:
ABCDE1234E

Enter Your Age:
30

Enter Your Salary:
50000

Enter Your CIBIL Score:
700

Congratulations! You are eligible for the loan.

Rate of Interest: 10.5%

Please Enter Your Address

Plot Number:
13/P

Street:
Sharada Nagar

City:
Kukatpally

District:
Medchal

State:
Telangana

Country:
India

Pincode:
500050

========== CUSTOMER DETAILS ==========

Name           : Reshma
Monthly Salary : 50000.0
Age            : 30
CIBIL Score    : 700

----------- ADDRESS -----------

Plot No   : 13/P
Street    : Sharada Nagar
City      : Kukatpally
District  : Medchal
State     : Telangana
Country   : India
Pincode   : 500050

======================================
```

---

## How to Run

1. Clone this repository.
2. Open the project in Eclipse IDE.
3. Run the main class.
4. Select the desired loan type.
5. Enter customer details.
6. View the loan eligibility and customer information.

---

## Future Improvements

- Eliminate duplicate code from different loan classes
- Store customer details using JDBC and MySQL
- Add Login Authentication
- Generate Unique Loan ID
- EMI Calculator
- Loan Status Tracking
- Exception Handling
- File Handling
- Unit Testing using JUnit
- Logging
- Spring Boot REST API
- Web-based User Interface

---

## Author

**Reshma**

This project was developed as part of my Core Java learning journey to strengthen my understanding of Object-Oriented Programming concepts and console-based Java application development.