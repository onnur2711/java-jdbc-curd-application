#  Employee Management System (Java + JDBC)

A **console-based Employee Management System** built using **Java, JDBC, and MySQL**, following a clean layered architecture.

---

##  Features

*  Add Employee
*  View All Employees
*  Update Employee Details
*  Delete Employee
* Supports full name input (handles spaces correctly)

---

## 🛠️ Tech Stack

* **Java (JDK 8+)**
* **JDBC**
* **MySQL**
* **Maven**
* **Eclipse IDE**

---

##  Project Structure

```id="p3m7qd"
src/main/java/com/emp
   ├── dao
   │     └── EmployeeDAO.java
   ├── entity
   │     └── Employee.java
   ├── main
   │     └── EmployeePresentation.java
   └── util
         └── DBUtil.java
```

---

##  Database Setup

```sql id="k3n2sl"
CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE Employee (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    salary INT,
    location VARCHAR(100),
    dept VARCHAR(100),
    age INT,
    dateOfJoin DATE
);
```

---

##  How to Run

1. Clone the repository

```id="bfl9gl"
git clone https://github.com/onnur2711/java-jdbc-curd-application.git
```

2. Open the project in **Eclipse**

3. Configure database credentials in `DBUtil.java`

```java id="q9clok"
String url = "jdbc:mysql://localhost:3306/employee_db";
String username = "root";
String password = "your_password";
```

4. Run:

```id="d9r2uh"
EmployeePresentation.java
```

---

##  Key Learnings

* JDBC CRUD operations
* PreparedStatement usage
* Clean layered architecture (DAO, Entity, Utility)
* Handling Scanner issues (`next()` vs `nextLine()`)
* Date conversion (`java.util.Date → java.sql.Date`)
* Exception handling in database applications

---

##  Sample Output

```id="n6lfu6"
===== Welcome to Employee Management =====

1. Insert
2. Read
3. Update
4. Delete
5. Exit

Enter Name:
Onnurbee Dudekula

Employee record inserted successfully!
```

---

## 👨‍💻 Author

**Onnurbee Dudekula**
🔗 GitHub: https://github.com/onnur2711

---

## ⭐ Support

If you like this project, give it a ⭐ on GitHub!
