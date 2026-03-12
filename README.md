# Address Book Management System

## Project Overview

The **Address Book Management System** is a Java-based application developed using **Core Java, Streams API, File IO, JDBC, MySQL, and Spring Boot REST APIs**.
The purpose of this project is to manage contact details efficiently while demonstrating various Java concepts and modern backend development practices.

The application allows users to create and manage address books, add and update contacts, search and sort records, store data in files, interact with a database, and expose the functionality through REST APIs.

This project was implemented step-by-step through **Use Cases (UC1–UC25)**, gradually enhancing the system from a simple console application to a fully functional RESTful service.

---

# Technologies Used

* **Java**
* **Java Collections & Streams API**
* **Spring Boot**
* **JDBC**
* **MySQL**
* **File IO**
* **OpenCSV**
* **Jackson (JSON processing)**
* **Maven**

---

# Project Structure

```
src/main/java
│
├── com.app.addressbook
│   ├── controller
│   │   └── AddressBookController
│   │
│   ├── database
│   │   └── DatabaseConnection
│   │
│   ├── model
│   │   └── Person
│   │
│   ├── service
│   │   └── AddressBook
│   │
│   └── AddressBookMainApplication
```

---

# Features Implemented

The development of this project followed a **Use Case based approach**, gradually adding new capabilities.

---

# Section 1 – Core Address Book Features

### UC1 – Create Contact

A `Person` class was created to store contact information such as:

* First Name
* Last Name
* Address
* City
* State
* Zip
* Phone Number
* Email

---
