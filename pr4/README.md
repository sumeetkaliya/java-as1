# Customer Records Management System

## Quick Setup (For New Users)

### 1. Run Docker Setup (First Time Only)
```bash
cd /home/sumeet/NetBeansProjects/pr4
chmod +x docker-setup.sh
./docker-setup.sh
```

This will:
- Install Docker on Ubuntu (if not present)
- Add user to docker group
- Pull MySQL 8.0 image
- Check for MySQL Connector and Java
- Set up everything automatically

**Note:** If added to docker group, logout and login OR run: `newgrp docker`

### 2. Start MySQL Docker Container
```bash
./start-mysql.sh
```

### 3. Run the Application
```bash
./run.sh
```

## Manual Setup

### Prerequisites
- Ubuntu Linux
- Docker
- Java 11 or higher
- MySQL Connector J

### Install Docker (Ubuntu)
```bash
# Update packages
sudo apt-get update

# Install Docker
sudo apt-get install -y docker.io

# Start Docker
sudo systemctl start docker
sudo systemctl enable docker

# Add user to docker group
sudo usermod -aG docker $USER
newgrp docker
```

### Install Java (if needed)
```bash
sudo apt-get install -y openjdk-17-jdk
```

### Get MySQL Connector
Download from: https://dev.mysql.com/downloads/connector/j/
Extract and place JAR in `lib/` folder

## Connection Details
- **Host:** localhost
- **Port:** 3306
- **Database:** customerdb
- **Username:** root
- **Password:** root123

## Docker Commands
```bash
# Stop MySQL
docker stop mysql-pr4

# Start existing container
docker start mysql-pr4

# Remove container
docker rm mysql-pr4

# View logs
docker logs mysql-pr4

# Access MySQL CLI
docker exec -it mysql-pr4 mysql -uroot -proot123 customerdb
```

## Features
- Add new customer records
- Save/Update existing records
- Delete records
- Find customers by name
- Navigate through records (First, Previous, Next, Last)
- Upload customer photographs
- View average annual income of married customers (using stored procedure)
- All data stored in MySQL database using JDBC

## Project Structure
```
pr4/
├── docker-setup.sh          # One-time Docker installation
├── start-mysql.sh           # Start MySQL container
├── run.sh                   # Compile and run application
├── lib/
│   └── mysql-connector-j-9.5.0.jar
└── src/main/java/com/mycompany/pr4/
    ├── Customer.java
    ├── DatabaseManager.java
    └── CustomerGUI.java
```

## Troubleshooting

### Permission Denied (Docker)
```bash
sudo usermod -aG docker $USER
newgrp docker
```

### MySQL Connection Failed
```bash
# Check if container is running
docker ps | grep mysql-pr4

# Restart container
docker restart mysql-pr4
```

### Port 3306 Already in Use
```bash
# Stop local MySQL if running
sudo systemctl stop mysql

# Or change port in start-mysql.sh and DatabaseManager.java
```
