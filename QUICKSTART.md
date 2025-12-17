# 🚀 QUICK START GUIDE

## ⚡ Run in 5 Minutes!

### Step 1: Download MySQL Connector (2 min)
1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Click "Platform Independent" → Download ZIP
3. Extract and copy `mysql-connector-java-8.x.x.jar`
4. Paste it into the `lib/` folder of this project

### Step 2: Set Up Database (1 min)

**Option A: MySQL Workbench (Recommended for Windows)**
1. Open MySQL Workbench
2. Connect to your local server
3. File → Run SQL Script → Select `database.sql`
4. Click "Start"

**Option B: Command Prompt**
```cmd
cd C:\Users\MSI\library-management-system
mysql -u root -p < database.sql
```

**Option C: PowerShell**
```powershell
cd C:\Users\MSI\library-management-system
Get-Content database.sql | mysql -u root -p
```

**Note**: If `mysql` command is not found, use MySQL Workbench or add MySQL to your PATH

### Step 3: Configure Connection (30 sec)
Edit `src/dao/DBConnection.java` lines 12-13:
```java
private static final String USER = "root";        // Your MySQL username
private static final String PASSWORD = "your_password_here";  // Your MySQL password
```

### Step 4: Run the Application (30 sec)
In VS Code:
1. Open `src/Main.java`
2. Click "Run" button above `main()` method
3. Done! 🎉

---

## 📋 What You'll See

### Application Features:
- **Books Tab**: Add, edit, delete, search books
- **Members Tab**: Manage library members
- **Loans Tab**: Loan books to members and process returns

### Sample Data Included:
- 5 books (Clean Code, Design Patterns, etc.)
- 4 members (John Doe, Jane Smith, etc.)

---

## 🆘 Quick Troubleshooting

| Error | Fix |
|-------|-----|
| "ClassNotFoundException" | Put MySQL Connector JAR in `lib/` folder |
| "Access denied" | Update password in `DBConnection.java` |
| "Unknown database" | Run `database.sql` script |

---

## 📚 Course Concepts Checklist

✅ Java Swing (JFrame, JPanel, JTabbedPane)  
✅ Layout Managers (BorderLayout, GridLayout)  
✅ Event Handling (ActionListener)  
✅ JTable + JScrollPane  
✅ JOptionPane (validation messages)  
✅ MVC Architecture  
✅ JDBC (DriverManager, Connection)  
✅ PreparedStatement (SQL injection prevention)  
✅ CRUD Operations (Create, Read, Update, Delete)  
✅ Try-with-resources  

---

## 🎨 Modern Design Features

- Blue/Green color scheme (#2196F3, #4CAF50)
- Professional table displays with colored headers
- Input validation with user-friendly messages
- Responsive layout with scroll support
- Clean, intuitive interface

---

## 💡 Testing the App

1. **Add a Book**: Go to Books tab → Fill form → Click "Add Book"
2. **Add a Member**: Go to Members tab → Fill form → Click "Add Member"
3. **Loan a Book**: Go to Loans tab → Select book & member → Click "Loan Book"
4. **Return a Book**: Select an ACTIVE loan → Click "Return Book"

Watch the quantities update automatically! 📊

---

## 📖 For More Details

See [README.md](README.md) for complete documentation.

---

**Need Help?** Check console output for detailed error messages.

**Ready to Run?** Open `src/Main.java` and press F5! 🚀
