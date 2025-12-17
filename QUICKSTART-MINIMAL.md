# 🚀 QUICK START - MINIMAL VERSION

## Run in 3 Steps!

### Step 1: Start MySQL (1 min)
1. Open **XAMPP Control Panel**
2. Click **Start** next to MySQL
3. Wait for it to turn green

### Step 2: Create Database (1 min)
1. Open **MySQL Workbench** → Connect to localhost
2. Paste this SQL in a new query tab:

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

3. Click the **⚡ lightning bolt** icon to execute

### Step 3: Run the App (30 sec)
1. Open `src/Main.java` in VS Code
2. Click **"Run"** button above `main()` method
3. Done! 🎉

---

## 📦 MySQL Connector Needed!

Download: https://dev.mysql.com/downloads/connector/j/
Put `mysql-connector-java-8.x.x.jar` in the `lib/` folder

---

## 📁 Project Structure (Only 4 Files!)

```
src/
├── Main.java              # Starts the app
├── LibraryApp.java        # The UI (all-in-one window)
├── DatabaseManager.java   # Talks to MySQL
└── Book.java              # Book data
```

**That's it! Super simple!** 🎯

---

## 💡 What You Can Do

- ➕ Add new books
- ✏️ Update book quantities
- 🗑️ Delete books
- 🔄 Refresh the table

---

## 🆘 Problems?

| Error | Fix |
|-------|-----|
| "ClassNotFoundException" | Put JAR file in `lib/` folder |
| "Cannot connect" | Start MySQL in XAMPP |
| "Unknown database" | Run the SQL script above |

---

**Ready? Open `Main.java` and press F5!** 🚀
