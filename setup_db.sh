#!/bin/bash

# Default values - change these or pass them as environment variables
DB_USER=${DB_USER:-postgres}
DB_PASSWORD=${DB_PASSWORD:-password}
DB_NAME="distributed_chat"

echo "Creating database $DB_NAME..."
PGPASSWORD=$DB_PASSWORD psql -U $DB_USER -c "CREATE DATABASE $DB_NAME;"

echo "Initializing tables..."
PGPASSWORD=$DB_PASSWORD psql -U $DB_USER -d $DB_NAME -f init.sql

echo "Database setup complete!"
