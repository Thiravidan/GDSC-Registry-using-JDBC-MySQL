#!/bin/bash

# setup_wsl.sh
# Automates the setup of MySQL, Java, and Maven in WSL

set -e # Exit immediately if a command exits with a non-zero status

echo "========= GDSC Registry WSL Setup ========="
echo "This script requires sudo privileges to install packages."
echo "You may be asked for your password."
echo "==========================================="

# 1. Update and Install Dependencies
echo "[1/4] Updating apt repositories and installing dependencies..."
sudo apt-get update
sudo apt-get install -y openjdk-17-jdk maven mysql-server

# 2. Check installation
java -version
mvn -version

# 3. Configure MySQL
echo "[2/4] Configuring MySQL..."
# Start MySQL Service
sudo service mysql start

# Try to set root password to 'password'
# We use a try-catch connection approach
echo "Attempting to configure MySQL user..."

if sudo mysql -e "ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY 'password'; FLUSH PRIVILEGES;" 2>/dev/null; then
    echo "Success: Root password set to 'password'."
else
    echo "Notice: Could not set root password using passwordless sudo. It might already be set."
    echo "Proceeding to database creation..."
fi

# 4. Create Database and Tables
echo "[3/4] Setting up Database Schema..."

# Try connecting with password 'password'
if mysql -u root -ppassword -e "source database/schema.sql" 2>/dev/null; then
    echo "Success: Database schema imported."
else
    echo "Error: Could not access MySQL with password 'password'."
    echo "If you have a different root password, please run:"
    echo "mysql -u root -p < database/schema.sql"
    exit 1
fi


echo "Database initialized."

echo "==========================================="
echo "Setup Complete!"
echo "To run the application: ./run_app.sh"
echo "==========================================="
