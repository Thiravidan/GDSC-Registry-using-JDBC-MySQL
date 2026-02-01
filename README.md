# GDSC Workshop Registry (Console Edition)

A simple console-based application to manage workshops.

- **Backend**: Plain Java + JDBC + Maven
- **Database**: MySQL

## 🛠️ Setup & Run Guide

### Option A: WSL (Windows Subsystem for Linux) / Linux

**1. Setup Environment**
Run the automated setup script to install dependencies (Java, Maven, MySQL) and configure the database.
```bash
chmod +x setup_wsl.sh
./setup_wsl.sh
```

**2. Run Application**
```bash
chmod +x run_app.sh
./run_app.sh
```

---

### Option B: Windows (Native PowerShell/CMD)

**1. Prerequisites**
Ensure you have the following installed manually:
-   **Java JDK 17+**
-   **Apache Maven**
-   **MySQL Server**

**2. Database Setup**
Open your terminal (PowerShell or CMD) and import the schema.
*Note: Make sure your MySQL service is running.*
```powershell
# Log in to MySQL and run the schema file
mysql -u root -p < database\schema.sql
```
*Enter your password (e.g., `password`) when prompted.*

**3. Run Application**
Navigate to the `backend` folder and run with Maven:
```powershell
cd backend
mvn clean compile exec:java -Dexec.mainClass="com.gdsc.App"
```

## 🔐 Credentials

-   **Admin**: `admin` / `admin123`  (Has full access + approvals)
-   **Member**: Register via the app (Requires Admin approval)

## 📄 User Guide
For a detailed step-by-step guide on how to use the menus and features, please read [USER_GUIDE.md](USER_GUIDE.md).

