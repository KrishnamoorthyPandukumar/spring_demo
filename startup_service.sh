#!/usr/bin/env bash
# Database Setup
set -e

# Set PostgreSQL password
export PGPASSWORD="password"

# Drop and create databases
echo "Dropping existing databases.."
dropdb -U postgres -h localhost --if-exists newtglobal
echo "Creating base databases"
createdb -U postgres -h localhost newtglobal

# Unset the password after running the commands
unset PGPASSWORD

# Build Project
./gradlew clean build

# Start the service
java -Dspring.config.location=src/main/resources/application.yml -jar build/libs/demo.jar