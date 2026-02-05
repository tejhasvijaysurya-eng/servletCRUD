# Java Servlet Project - Customer limit transactions

A **backend-only Java web application** built using **Servlets, JDBC, MySQL, Tomcat, and Postman**.

---

## Project Overview

This application currently supports **creating and managing customer records** using **HTTP APIs**, tested via **Postman**.

It follows a **basic MVC-style architecture**:
- **Servlets** act as controllers
- **DAO layer** handles database operations using JDBC
- **Model classes** represent database entities

There is **no frontend UI** in this project. All functionalities are verified using **Postman**, making it a backend-focused learning project.

---

## Database Design

The project is designed based on an **ER Diagram**, which defines the core entities and their relationships, including customers, transactions, limits, and logs.

<img width="1364" height="876" alt="ER Diagram" src="https://github.com/user-attachments/assets/ba7045f7-f0ab-42d6-80c9-8ae4ba2dd178" />

---

## Current Features

- Create, update, fetch, and delete customer records
- Process customer transactions with daily limit validation
- Log successful and rejected transactions
- Backend-only implementation using Servlets and JDBC
- API testing using Postman
- Code quality enforced using **SonarQube**

---

## Future Enhancements

- Add authentication and authorization
- Add Session Generation
- Add Encryption and Decryption
- Add Structured Data Processing


---

## Tech Stack

- **Java (JDK 17)**
- **Servlets**
- **JDBC**
- **MySQL**
- **Apache Tomcat 9**
- **Postman**
- **Maven**
