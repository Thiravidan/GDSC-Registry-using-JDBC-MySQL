# GDSC Registry - Console Application User Guide

This guide explains how to navigate and use the GDSC Registry Console Application.

## 1. Starting the Application
When you run the app, you will see the **Welcome Screen**:

```text
Welcome to GDSC Workshop Registry (Console Edition)

--- Welcome ---
1. Login
2. Register
3. Exit
Enter choice:
```

## 2. Registration (New Users)
If you are a new member, you must register first.
1.  Select **2. Register**.
2.  Enter a **Username** and **Password**.
3.  You will see: `[+] Registration successful! Your account is PENDING approval.`

> **Note**: You cannot log in immediately. An **Admin** must approve your account first.

## 3. Login
Select **1. Login** and enter your credentials.

### Login as Admin
-   **Username**: `admin`
-   **Password**: `admin123`
-   *Admins have access to all features including Database management and Approvals.*

### Login as Member
-   **Username**: *(Your registered username)*
-   **Password**: *(Your password)*
-   *Members can only View and Search workshops.*

---

## 4. Admin Features (The Admin Menu)
Once logged in as Admin, you have the following options:

### Manage Workshops
-   **1. List Workshops**: View all upcoming events.
-   **2. Add Workshop**: Create a new event. You will be asked for Title, Speaker, and Date.
-   **3. Update Workshop**: Edit an existing event. You need the **ID** (from List Workshops). Press Enter to skip fields you don't want to change.
-   **4. Delete Workshop**: Remove an event permanently using its **ID**.
-   **5. Search Workshops**: Find events by Title or Speaker name.

### 🛡️ Approve Members (Option 7)
This is the most important feature for managing users.

1.  Select **7. Approvals (Member Request)**.
2.  The system will list all users who registered but are still **PENDING**.
    ```text
    --- Pending Approvals ---
    ID: 2 | Username: kishore
    
    Enter User ID to approve (or 0 to cancel):
    ```
3.  Type the **ID** of the user you want to approve (e.g., `2`) and press Enter.
4.  The user is now **Active** and can log in!

---

## 5. Member Features
Once logged in as a Member (after approval), you can:
-   **1. List Workshops**: See what events are available.
-   **2. Search Workshops**: Find specific events.
-   **3. Logout**: Return to the main welcome screen.
