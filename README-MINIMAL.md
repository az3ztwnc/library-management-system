# 📚 Library Management System - MINIMAL VERSION

A simple Java Swing desktop application for managing library books. Simplified to just 4 files!

![Java](https://img.shields.io/badge/Java-11%2B-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0%2B-orange)

---

## ✨ Features

- ✅ Add, update, and delete books
- ✅ View all books in a table
- ✅ Track book quantities
- ✅ Simple single-window interface

---

## 📁 Project Structure (Only 4 Files!)

```
src/
├── Main.java              # Application entry point
├── LibraryApp.java        # Simple GUI (all-in-one)
├── DatabaseManager.java   # All database operations
└── Book.java              # Book model
```

---

## 🚀 Quick Start

### 1. Setup Database (2 min)
1. Install XAMPP and start MySQL
2. Open MySQL Workbench → Connect to localhost
3. Run this SQL:

```sql
CREATE DATABASE librarydb;
USE librarydb;

CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    quantity INT DEFAULT 1
);

INSERT INTO books (title, author, quantity) VALUES
('Clean Code', 'Robert C. Martin', 5),
('Design Patterns', 'Gang of Four', 3),
('Head First Java', 'Kathy Sierra', 8);
```

### 2. Add MySQL Connector (1 min)
1. Download: https://dev.mysql.com/downloads/connector/j/
2. Extract `mysql-connector-java-8.x.x.jar`
3. Put it in the `lib/` folder

### 3. Run the App (30 sec)
1. Open `src/Main.java` in VS Code
2. Click "Run" above the `main()` method
3. Done! 🎉

---

## 💻 Usage

- **Add Book**: Fill in the form → Click "Add Book"
- **Update Book**: Select a row → Change quantity → Click "Update"
- **Delete Book**: Select a row → Click "Delete"
- **Refresh**: Click "Refresh" to reload data

---

## 🎓 Concepts Demonstrated

| Concept | Location |
|---------|----------|
| Java Swing | LibraryApp.java |
| JDBC | DatabaseManager.java |
| PreparedStatement | DatabaseManager.java |
| MVC Pattern | Separate Model/View/Data files |
| Event Handling | LibraryApp.java (button listeners) |
| JTable | LibraryApp.java |

---

## 🔧 Configuration

If you need to change database credentials, edit `DatabaseManager.java`:

```java
private static final String USER = "root";
private static final String PASSWORD = ""; // XAMPP default is empty
```

---

## 🐛 Troubleshooting

| Problem | Solution |
|---------|----------|
| ClassNotFoundException | Add MySQL Connector JAR to `lib/` folder |
| Cannot connect to database | Start MySQL in XAMPP Control Panel |
| Unknown database | Run the SQL script to create `librarydb` |

---

## 📝 Database Schema

```sql
books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255),
    author VARCHAR(255),
    quantity INT
)
```

---

**Simple. Clean. Functional.** 🚀
