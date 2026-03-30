package com.mycompany.pr5;

import java.sql.*;
import java.util.*;

public class CategoryTreePrinter {
    private static final String URL = "jdbc:mysql://localhost:3306/categorydb?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "root123";

    private Connection conn;
    private List<Category> categories;

    public CategoryTreePrinter() throws SQLException {
        conn = DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void initializeDatabase() throws SQLException {
        Statement stmt = conn.createStatement();
        
        // Drop and recreate table to avoid FK constraints
        stmt.execute("DROP TABLE IF EXISTS Category_Master");
        
        stmt.execute("CREATE TABLE Category_Master (" +
            "category_id INT PRIMARY KEY, " +
            "category_name VARCHAR(100), " +
            "parent_category_id INT, " +
            "FOREIGN KEY (parent_category_id) REFERENCES Category_Master(category_id))");
        
        // Insert sample data
        stmt.execute("INSERT INTO Category_Master VALUES (1, 'Clothing', NULL)");
        stmt.execute("INSERT INTO Category_Master VALUES (2, 'Male Clothing', 1)");
        stmt.execute("INSERT INTO Category_Master VALUES (3, 'Female Clothing', 1)");
        stmt.execute("INSERT INTO Category_Master VALUES (4, 'Shirts', 2)");
        stmt.execute("INSERT INTO Category_Master VALUES (5, 'Dress Material', 3)");
        stmt.execute("INSERT INTO Category_Master VALUES (6, 'Trousers', 2)");
        stmt.execute("INSERT INTO Category_Master VALUES (7, 'Gowns', 3)");
        stmt.execute("INSERT INTO Category_Master VALUES (8, 'Silk Dress Material', 5)");
        stmt.execute("INSERT INTO Category_Master VALUES (9, 'T-Shirts', 4)");
        stmt.execute("INSERT INTO Category_Master VALUES (10, 'Full-Arm Shirts', 4)");
        stmt.execute("INSERT INTO Category_Master VALUES (11, 'Patiala-Dress', 5)");
        
        stmt.close();
    }

    private void loadCategories() throws SQLException {
        categories = new ArrayList<>();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM Category_Master ORDER BY category_id");
        
        while (rs.next()) {
            categories.add(new Category(
                rs.getInt("category_id"),
                rs.getString("category_name"),
                rs.getObject("parent_category_id", Integer.class)
            ));
        }
        rs.close();
        stmt.close();
    }

    public void printTree() {
        System.out.println("\n=== Category Tree ===\n");
        
        // Find root categories (parent_category_id is NULL)
        for (Category category : categories) {
            if (category.getParentCategoryId() == null) {
                printNode(category, "", true);
            }
        }
    }

    private void printNode(Category category, String prefix, boolean isLast) {
        System.out.println(prefix + (isLast ? "└── " : "├── ") + category.getCategoryName());
        
        // Find children
        List<Category> children = new ArrayList<>();
        for (Category c : categories) {
            if (c.getParentCategoryId() != null && 
                c.getParentCategoryId() == category.getCategoryId()) {
                children.add(c);
            }
        }
        
        // Print children
        for (int i = 0; i < children.size(); i++) {
            boolean isLastChild = (i == children.size() - 1);
            printNode(children.get(i), prefix + (isLast ? "    " : "│   "), isLastChild);
        }
    }

    public void close() throws SQLException {
        if (conn != null) conn.close();
    }

    public static void main(String[] args) {
        try {
            CategoryTreePrinter printer = new CategoryTreePrinter();
            
            // Initialize database with sample data
            System.out.println("Initializing database...");
            printer.initializeDatabase();
            System.out.println("Database initialized!");
            
            // Reload and print tree
            printer.loadCategories();
            printer.printTree();
            
            printer.close();
        } catch (SQLException e) {
            System.err.println("Database Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
