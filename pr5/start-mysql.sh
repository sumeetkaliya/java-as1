#!/bin/bash

# Note: This project uses the shared MySQL container from pr4
# If pr4's MySQL is running, we'll use that. Otherwise, start a new one.

echo "Checking MySQL container..."

if docker ps | grep -q "mysql-pr4"; then
    echo "✓ Using existing MySQL container (mysql-pr4)"
    echo "Creating categorydb database..."
    docker exec mysql-pr4 mysql -uroot -proot123 -e "CREATE DATABASE IF NOT EXISTS categorydb;" 2>/dev/null
    echo "✓ Database ready!"
elif docker ps | grep -q "mysql-pr5"; then
    echo "✓ MySQL container (mysql-pr5) is already running"
else
    echo "Starting new MySQL Docker container..."
    docker rm -f mysql-pr5 2>/dev/null
    
    docker run -d \
      --name mysql-pr5 \
      --network host \
      -e MYSQL_ROOT_PASSWORD=root123 \
      -e MYSQL_DATABASE=categorydb \
      mysql:8.0
    
    echo "Waiting for MySQL to start..."
    sleep 20
    echo "✓ MySQL is ready!"
fi

echo ""
echo "Connection details:"
echo "  Host: localhost"
echo "  Port: 3306"
echo "  Database: categorydb"
echo "  Username: root"
echo "  Password: root123"

