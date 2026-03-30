#!/bin/bash

# Start MySQL in Docker
echo "Starting MySQL Docker container..."

# Remove existing container if present
docker rm -f mysql-pr4 2>/dev/null

docker run -d \
  --name mysql-pr4 \
  --network host \
  -e MYSQL_ROOT_PASSWORD=root123 \
  -e MYSQL_DATABASE=customerdb \
  mysql:8.0

echo "Waiting for MySQL to start..."
sleep 20

echo "MySQL is ready!"
echo "Connection details:"
echo "  Host: localhost"
echo "  Port: 3306"
echo "  Database: customerdb"
echo "  Username: root"
echo "  Password: root123"
echo ""
echo "To stop: docker stop mysql-pr4"
echo "To remove: docker rm mysql-pr4"
