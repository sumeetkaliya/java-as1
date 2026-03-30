#!/bin/bash

# Docker Setup Script for Ubuntu
# This script installs Docker and sets up the environment

echo "=========================================="
echo "Docker Setup for Customer Management App"
echo "=========================================="
echo ""

# Check if running on Ubuntu
if ! grep -q "Ubuntu" /etc/os-release 2>/dev/null; then
    echo "Warning: This script is designed for Ubuntu"
    read -p "Continue anyway? (y/n): " choice
    if [ "$choice" != "y" ]; then
        exit 1
    fi
fi

# Check if Docker is already installed
if command -v docker &> /dev/null; then
    echo "✓ Docker is already installed"
    docker --version
else
    echo "Installing Docker..."
    
    # Update package index
    sudo apt-get update
    
    # Install prerequisites
    sudo apt-get install -y ca-certificates curl gnupg lsb-release
    
    # Add Docker's official GPG key
    sudo mkdir -p /etc/apt/keyrings
    curl -fsSL https://download.docker.com/linux/ubuntu/gpg | sudo gpg --dearmor -o /etc/apt/keyrings/docker.gpg
    
    # Set up repository
    echo \
      "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.gpg] https://download.docker.com/linux/ubuntu \
      $(lsb_release -cs) stable" | sudo tee /etc/apt/sources.list.d/docker.list > /dev/null
    
    # Install Docker Engine
    sudo apt-get update
    sudo apt-get install -y docker-ce docker-ce-cli containerd.io docker-compose-plugin
    
    echo "✓ Docker installed successfully"
fi

# Add current user to docker group
if ! groups $USER | grep -q docker; then
    echo "Adding $USER to docker group..."
    sudo usermod -aG docker $USER
    echo "✓ User added to docker group"
    echo ""
    echo "⚠️  IMPORTANT: You need to log out and log back in for group changes to take effect"
    echo "   Or run: newgrp docker"
    echo ""
fi

# Start Docker service
echo "Starting Docker service..."
sudo systemctl start docker
sudo systemctl enable docker
echo "✓ Docker service started"

# Test Docker installation
echo ""
echo "Testing Docker installation..."
if sudo docker run --rm hello-world &> /dev/null; then
    echo "✓ Docker is working correctly"
else
    echo "✗ Docker test failed"
    exit 1
fi

# Pull MySQL image
echo ""
echo "Pulling MySQL 8.0 image..."
sudo docker pull mysql:8.0
echo "✓ MySQL image downloaded"

# Check for MySQL connector
echo ""
echo "Checking MySQL Connector..."
if [ -f "lib/mysql-connector-j-9.5.0.jar" ]; then
    echo "✓ MySQL Connector found"
elif [ -f "$HOME/Downloads/mysql-connector-j-9.5.0/mysql-connector-j-9.5.0.jar" ]; then
    echo "Copying MySQL Connector from Downloads..."
    mkdir -p lib
    cp "$HOME/Downloads/mysql-connector-j-9.5.0/mysql-connector-j-9.5.0.jar" lib/
    echo "✓ MySQL Connector copied"
else
    echo "⚠️  MySQL Connector not found!"
    echo "   Download from: https://dev.mysql.com/downloads/connector/j/"
    echo "   Or extract from: $HOME/Downloads/mysql-connector-j-*.zip"
    echo "   Place in: $(pwd)/lib/mysql-connector-j-9.5.0.jar"
fi

# Check for Java
echo ""
echo "Checking Java installation..."
if command -v java &> /dev/null; then
    echo "✓ Java is installed"
    java -version 2>&1 | head -1
else
    echo "⚠️  Java not found. Installing OpenJDK 17..."
    sudo apt-get install -y openjdk-17-jdk
    echo "✓ Java installed"
fi

echo ""
echo "=========================================="
echo "Setup Complete!"
echo "=========================================="
echo ""
echo "Next steps:"
echo "1. If you were added to docker group, run: newgrp docker"
echo "2. Start MySQL: ./start-mysql.sh"
echo "3. Run application: ./run.sh"
echo ""
