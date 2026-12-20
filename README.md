# Student Management System

A Java-based Student Management System developed using **Java Swing, JDBC, and MySQL**. This desktop application provides an interactive interface to manage student records and monitor student information through a dashboard.

## Features

- Add student records with automatic or manual Student IDs.
- View and refresh student records.
- Update student details, including Student ID.
- Delete student records with confirmation.
- Search students by name or department.
- Dashboard displaying:
  - Total Students
  - Total Departments
  - Latest 5 IDs
  - Average Age
- MySQL database integration using JDBC.
- Starlight Blue user interface.

## Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- IntelliJ IDEA
- MySQL Connector/J

## Application Screenshot

### Dashboard


## Application Screenshot

### Dashboard

![Student Management System Dashboard](https://github.com/Karthikeyanmac/Student-Management-System/blob/main/Screenshot/Screenshot%201%20%E2%80%93%20Main%20Dashboard.png)

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    department VARCHAR(100) NOT NULL
);
```

## Configuration

Update the database connection details in the Java source code:

```java
private static final String URL =
    "jdbc:mysql://localhost:3306/student_db";

private static final String USER = "root";

private static final String PASSWORD =
    "YOUR_MYSQL_PASSWORD";
```

Replace the placeholder with your local MySQL password. Never upload your real password to GitHub.

Add MySQL Connector/J to your project's dependencies.

## How to Run

1. Install JDK 17 or later.
2. Install and start MySQL Server.
3. Create the database and table using the SQL commands above.
4. Configure the MySQL connection.
5. Add MySQL Connector/J to the project.
6. Run `StudentManagementGUI.java` from IntelliJ IDEA.

## Project Structure

```text
StudentManagement/
├── src/
│   ├── DBConnection.java
│   ├── Main.java
│   ├── StudentManagementGUI.java
│   └── StudentManagementSystem.java
├── .gitignore
└── README.md
```

## Project Objective

The objective of this project is to demonstrate Java desktop application development, database connectivity, CRUD operations, and interactive GUI implementation.

---

**Developed using Java and MySQL.**
