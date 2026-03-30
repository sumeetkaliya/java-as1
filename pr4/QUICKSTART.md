# Customer Records Management System

A Java Swing application for managing retail customer records with MySQL database backend.

## Features
- Complete customer information management (addresses, phones, fax, cellular, pager)
- Photograph upload and display
- CRUD operations (Create, Read, Update, Delete)
- Search functionality
- Record navigation (First, Previous, Next, Last)
- Average income calculation for married customers (stored procedure)
- JDBC integration with MySQL

## Quick Start

### For New Users (Ubuntu)
```bash
# 1. Clone/extract the project
cd pr4

# 2. Run one-time setup
./docker-setup.sh

# 3. Start MySQL
./start-mysql.sh

# 4. Run application
./run.sh
```

### For Existing Docker Users
```bash
./start-mysql.sh  # Start MySQL container
./run.sh          # Run application
```

## Requirements
- Ubuntu Linux
- Docker
- Java 11+
- MySQL Connector J (included in lib/)

## Database
- MySQL 8.0 (Docker container)
- Database: customerdb
- Credentials: root/root123
- Port: 3306

## Project Structure
```
pr4/
├── docker-setup.sh          # Install Docker & dependencies
├── start-mysql.sh           # Start MySQL container
├── run.sh                   # Compile & run app
├── lib/
│   └── mysql-connector-j-9.5.0.jar
└── src/main/java/com/mycompany/pr4/
    ├── Customer.java        # Model
    ├── DatabaseManager.java # JDBC operations
    └── CustomerGUI.java     # Swing GUI
```

## Sharing This Project
When sharing, include:
1. All source files
2. `lib/mysql-connector-j-9.5.0.jar`
3. All shell scripts (docker-setup.sh, start-mysql.sh, run.sh)
4. This README

Users just need to run `./docker-setup.sh` once, then use the application!
