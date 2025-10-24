# Library Management System

A Java console application to manage books, users, and loans in a library with full CRUD operations, search, issue/return features, and table-formatted output.

---

## Project Structure

LibraryManagementSystem/
│
├── Main.java
├── README.md
└── model/
    ├── Book.java
    ├── User.java
    ├── Loan.java
    ├── Library.java
    ├── Item.java
    └── Manageable.java


---

## Features

1. **Manage Books & Users**
   - Add, Modify, Delete Books
   - Add, Modify, Delete Users
   - Validate user email (`@gmail.com`)
   - Modify selective fields or all fields

2. **Issue Book**
   - Issue book to user
   - Set loan duration in days
   - Checks availability

3. **Return Book (by Loan Code)**
   - Return using unique LoanCode
   - Shows message if already returned

4. **List**
   - List all Books, Users, or Loans
   - Displayed in **neat table format**

5. **Search**
   - Search Book by ID or Title
   - Search User by ID
   - Table-formatted output

6. **Save & Exit**
   - Save library to file
   - Option to **merge** with existing data
   - Exit application

7. **Load Library**
   - Load from file
   - Option to **merge** with existing library or **replace**

---

## Class Diagram

     ┌────────────┐
     │   Item     │  <-- abstract class
     └────────────┘
      ▲          ▲
      │          │
 ┌────────┐  ┌────────┐
 │  Book  │  │  User  │  <-- implements Manageable
 └────────┘  └────────┘
      │          │
      │          │
      └───┐      │
          ▼      ▼
        ┌────────────┐
        │   Loan     │  <-- HAS-A relationship with Book & User
        └────────────┘

---

**Legend:**  
- **IS-A:** `Book IS-A Item`, `User IS-A Manageable`  
- **HAS-A:** `Loan HAS-A Book` & `Loan HAS-A User`  
- **Manageable:** Interface providing `modify()` and `display()` methods  

---

## Sample Output

**Books Table**

| ID   | Title              | Author         | ISBN      | Avail/Total|
|------|--------------------|----------------|-----------|------------|
| 101  | Java Programming   | Abhiram        | JD-12345  | 10 / 10    |

**Users Table**

| ID   | Name        | Email            |
|------|-------------|------------------|
| 102  | Sai         | sai64@gmail.com  |

**Loans Table**

| LoanCode  | BID  | UID  | LoanDate    | DueDate     | ReturnDate |
|-----------|------|------|------------|--------------|------------|
| 4726ddea  | 101  | 102  | 2025-10-24 | 2025-10-30   | -          |

---

## OOP Concepts Used

- **Abstraction:** `Item` abstract class, `Manageable` interface  
- **Inheritance:** `Book` extends `Item`  
- **Polymorphism:** Method overriding in `Book` and `User`  
- **Encapsulation:** Private fields with getters/setters  
- **HAS-A Relationship:** `Loan` contains `Book` and `User` references  
- **Constructor Chaining:** Used in `Book` and `User` constructors  
- **Dynamic Binding:** Runtime polymorphism when calling `display()`  

---

## How to Run

1. Clone the repository
2. Open in VS Code or any Java IDE
3. Compile and run `Main.java`
4. Interact via console menu


---

## Notes

- Enter `@gmail.com` for user emails; validation included
- Loans are tracked using unique `LoanCode`
- Table-formatted output makes it easy to read
- Merge or replace options allow flexible saving/loading

---

This project demonstrates a fully functional library management system with **user-friendly console interface**, proper **OOP design**, and **persistent storage**.
