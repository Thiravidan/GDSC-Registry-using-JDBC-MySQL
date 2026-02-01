#!/bin/bash
# update_schema.sh

echo "Attempting to update database schema using password 'password'..."
mysql -u root -ppassword < database/schema.sql

if [ $? -eq 0 ]; then
    echo "✅ Success! Database updated."
else
    echo "❌ Failed to connect. Please check your password."
fi
