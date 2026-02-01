#!/bin/bash

# run_app.sh
echo "Starting GDSC Registry Console App..."

# Ensure MySQL is running
if ! pgrep mysqld > /dev/null; then
    echo "Starting MySQL service..."
    sudo service mysql start
fi

cd backend
mvn clean compile exec:java -Dexec.mainClass="com.gdsc.App"
