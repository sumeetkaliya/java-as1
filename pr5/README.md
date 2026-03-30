# Category Tree Printer

A Java program that displays hierarchical category data from MySQL database in a tree structure.

## Problem Statement
Given a table `Category_Master` with unlimited depth parent-child hierarchy:
- category_id (PK)
- category_name
- parent_category_id (FK to category_id)

Print the category tree with proper indentation showing the hierarchy.

## Quick Start

### 1. Ensure MySQL is Running
```bash
cd /home/sumeet/NetBeansProjects/pr5
./start-mysql.sh
```
(Uses shared MySQL from pr4 if available)

### 2. Run the Program
```bash
./run.sh
```

The program will:
1. Create the Category_Master table
2. Insert sample data (11 categories)
3. Display the hierarchical tree

## Sample Output
```
=== Category Tree ===

└── Clothing
    ├── Male Clothing
    │   ├── Shirts
    │   │   ├── T-Shirts
    │   │   └── Full-Arm Shirts
    │   └── Trousers
    └── Female Clothing
        ├── Dress Material
        │   ├── Silk Dress Material
        │   └── Patiala-Dress
        └── Gowns
```

## Database Schema
```sql
CREATE TABLE Category_Master (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(100),
    parent_category_id INT,
    FOREIGN KEY (parent_category_id) REFERENCES Category_Master(category_id)
);
```

## Sample Data
| category_id | category_name | parent_category_id |
|-------------|---------------|-------------------|
| 1 | Clothing | NULL |
| 2 | Male Clothing | 1 |
| 3 | Female Clothing | 1 |
| 4 | Shirts | 2 |
| 5 | Dress Material | 3 |
| 6 | Trousers | 2 |
| 7 | Gowns | 3 |
| 8 | Silk Dress Material | 5 |
| 9 | T-Shirts | 4 |
| 10 | Full-Arm Shirts | 4 |
| 11 | Patiala-Dress | 5 |

## How It Works
1. Loads all categories from database
2. Finds root categories (parent_category_id = NULL)
3. Recursively prints each node with its children
4. Uses tree characters (├──, └──, │) for visual hierarchy

## Files
- `Category.java` - Model class
- `CategoryTreePrinter.java` - Main program with tree printing logic
- `start-mysql.sh` - Ensure MySQL is running
- `run.sh` - Compile and run

## Connection Details
- Host: localhost
- Port: 3306
- Database: categorydb
- Username: root
- Password: root123

**Note:** This project shares the MySQL container with pr4 to avoid port conflicts.
