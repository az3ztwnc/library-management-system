# 📚 Library Management System

A simple Java Swing desktop application for managing library operations including books, members, and loans. Built using MVC architecture with JDBC MySQL integration.

![Java](https://img.shields.io/badge/Java-11%2B-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0%2B-orange)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-green)

---

## 🎯 Features

### 📖 Books Management
- ✅ Add, update, and delete books
- 🔍 Search books by title or author
- 📊 View all books in a sortable table
- 📦 Track book quantities

### 👥 Members Management
- ✅ Add, update, and delete library members
- 🔍 Search members by name or email
- 📋 View member details
- ✉️ Validate email addresses

### 📋 Loans & Returns
- 📤 Loan books to members with due dates
- 📥 Return books and update quantities
- ⏰ Track loan dates and due dates
- ✔️ Automatic quantity management
- 🚨 View loan status (ACTIVE/RETURNED)

---

## 🏗️ Architecture

### MVC Pattern (Model-View-Controller)

```
src/
├── model/              # Data entities (POJOs)
│   ├── Book.java
│   ├── Member.java
│   └── Loan.java
├── dao/                # Data Access Objects (JDBC)
│   ├── DBConnection.java
│   ├── BookDAO.java
│   ├── MemberDAO.java
│   └── LoanDAO.java
├── view/               # GUI components (Swing)
│   ├── MainFrame.java
│   ├── BooksPanel.java
│   ├── MembersPanel.java
│   └── LoansPanel.java
├── controller/         # Business logic
│   ├── BookController.java
│   ├── MemberController.java
│   └── LoanController.java
└── Main.java           # Application entry point
```

---

## 🎓 Course Concepts Demonstrated

| Concept | Implementation | File Location |
|---------|----------------|---------------|
| **Java Swing GUI** | JFrame, JPanel, JTabbedPane | [view/MainFrame.java](src/view/MainFrame.java) |
| **Layout Managers** | BorderLayout, GridLayout, FlowLayout | All `*Panel.java` files |
| **Event Handling** | ActionListener on buttons | All `*Controller.java` files |
| **JTable + JScrollPane** | Scrollable data tables | All `*Panel.java` files |
| **JOptionPane** | Validation & success messages | All `*Controller.java` files |
| **MVC Architecture** | Separation of concerns | Entire project structure |
| **JDBC Connection** | DriverManager.getConnection() | [dao/DBConnection.java](src/dao/DBConnection.java) |
| **PreparedStatement** | Parameterized queries | All `*DAO.java` files |
| **CRUD Operations** | Create, Read, Update, Delete | All `*DAO.java` files |
| **Try-with-Resources** | Automatic resource management | All `*DAO.java` files |
| **Data Validation** | Input checking & error handling | All `*Controller.java` files |

---

## 🚀 Installation & Setup

### Prerequisites

1. **Java JDK 11+**
   ```bash
   # Check Java installation
   java -version
   ```
   Download: [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)

2. **MySQL Server 8.0+**
   ```bash
   # Check MySQL installation
   mysql --version
   ```
   Download: [MySQL Community Server](https://dev.mysql.com/downloads/mysql/)

3. **VS Code with Java Extension Pack**
   - Open VS Code
   - Go to Extensions (`Ctrl+Shift+X`)
   - Install **"Extension Pack for Java"** by Microsoft

### Step-by-Step Setup

#### 1️⃣ Clone/Download the Project
```bash
git clone <your-repository-url>
cd library-management-system
```

#### 2️⃣ Download MySQL Connector/J
1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Download **Platform Independent** ZIP
3. Extract and find `mysql-connector-java-8.x.x.jar`
4. Place it in the `lib/` folder:
   ```
   library-management-system/
   └── lib/
       └── mysql-connector-java-8.0.33.jar
   ```

#### 3️⃣ Set Up MySQL Database

**Option A: MySQL Command Line**
```bash
mysql -u root -p
# Enter your password, then:
source /path/to/database.sql
exit
```

**Option B: MySQL Workbench**
1. Open MySQL Workbench
2. Connect to your server
3. File → Run SQL Script → Select `database.sql`

**Option C: phpMyAdmin (XAMPP/WAMP)**
1. Go to http://localhost/phpmyadmin
2. Click "Import"
3. Choose `database.sql` → Click "Go"

#### 4️⃣ Configure Database Connection

Edit `src/dao/DBConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/librarydb";
private static final String USER = "root";          // ← Your MySQL username
private static final String PASSWORD = "yourpass";  // ← Your MySQL password
```

#### 5️⃣ Configure VS Code Classpath

Create `.vscode/settings.json`:

```json
{
    "java.project.referencedLibraries": [
        "lib/**/*.jar"
    ]
}
```

#### 6️⃣ Run the Application

**Method 1: Using VS Code**
1. Open `src/Main.java`
2. Click the "Run" button above `main()` method
3. Or press `F5`

**Method 2: Command Line**
```bash
# Compile
javac -cp "lib/*" -d bin src/**/*.java src/*.java

# Run (Linux/Mac)
java -cp "bin:lib/*" Main

# Run (Windows)
java -cp "bin;lib/*" Main
```

---

## 💻 Usage Guide

### Books Tab
1. **Add Book**: Fill in the form → Click "Add Book"
2. **Update Book**: Select a row → Modify fields → Click "Update Book"
3. **Delete Book**: Select a row → Click "Delete Book" → Confirm
4. **Search**: Enter keyword → Click "Search"

### Members Tab
1. **Add Member**: Fill in the form → Click "Add Member"
2. **Update Member**: Select a row → Modify fields → Click "Update Member"
3. **Delete Member**: Select a row → Click "Delete Member" → Confirm
4. **Search**: Enter keyword → Click "Search"

### Loans Tab
1. **Loan Book**: 
   - Select a book from dropdown
   - Select a member from dropdown
   - Set loan and due dates
   - Click "Loan Book"
   - ✅ Book quantity decreases automatically

2. **Return Book**:
   - Select an ACTIVE loan from the table
   - Click "Return Book"
   - ✅ Book quantity increases automatically

---

## 🎨 Design Features

- **Modern Color Scheme**: Blue (#2196F3), Green (#4CAF50), Orange (#FF9800)
- **Professional Tables**: Sortable columns with colored headers
- **Responsive Layout**: Resizable panels with scroll support
- **User-Friendly**: Clear labels, tooltips, and validation messages
- **Clean Interface**: Organized tabs with intuitive forms

---

## 🔧 Database Schema

### Books Table
```sql
CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    category VARCHAR(100),
    isbn VARCHAR(20) UNIQUE,
    quantity INT DEFAULT 1
);
```

### Members Table
```sql
CREATE TABLE members (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(255) UNIQUE
);
```

### Loans Table
```sql
CREATE TABLE loans (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    loan_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (member_id) REFERENCES members(id)
);
```

---

## 🐛 Troubleshooting

### Problem: `ClassNotFoundException: com.mysql.cj.jdbc.Driver`
**Solution**: Add MySQL Connector JAR to `lib/` folder and configure classpath

### Problem: `Access denied for user 'root'@'localhost'`
**Solution**: Update username/password in `DBConnection.java`

### Problem: `Unknown database 'librarydb'`
**Solution**: Run `database.sql` script in MySQL

### Problem: Tables are empty
**Solution**: Check if sample data was inserted (included in `database.sql`)

### Problem: VS Code doesn't recognize Java
**Solution**: Install "Extension Pack for Java" extension

### Problem: Buttons don't respond
**Solution**: Check if controllers are initialized in `Main.java`

---

## 📝 Sample Data

The database includes sample data:

**Books**: Clean Code, Design Patterns, Introduction to Algorithms, etc.  
**Members**: John Doe, Jane Smith, Bob Johnson, Alice Williams

You can use this data to test the application immediately after setup.

---

## 🤝 Contributing

This is a course project demonstrating Java Swing and JDBC concepts. Feel free to:
- Add new features (overdue notifications, reports, etc.)
- Improve UI design
- Add unit tests
- Optimize database queries

---

## 📄 License

This project is created for educational purposes. Feel free to use and modify.

---

## 👨‍💻 Author

**Your Name**  
Course Project - Library Management System

---

## 🙏 Acknowledgments

- Java Swing Documentation
- MySQL Documentation
- VS Code Java Extension Team

---

## 📞 Support

For issues or questions:
1. Check the Troubleshooting section
2. Review error messages in console
3. Verify database connection
4. Check MySQL Connector JAR is in `lib/` folder

---

**Happy Coding! 🚀**
