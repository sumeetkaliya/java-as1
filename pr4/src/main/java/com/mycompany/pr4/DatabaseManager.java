package com.mycompany.pr4;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String URL = "jdbc:mysql://localhost:3306/customerdb?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "root123";
    
    private Connection conn;

    public DatabaseManager() throws SQLException {
        conn = DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void initializeDatabase() throws SQLException {
        Statement stmt = conn.createStatement();
        
        // Create table
        String createTable = "CREATE TABLE IF NOT EXISTS customers (" +
            "id INT PRIMARY KEY AUTO_INCREMENT, " +
            "name VARCHAR(100), " +
            "home_address VARCHAR(200), " +
            "home_phone VARCHAR(20), " +
            "business_address VARCHAR(200), " +
            "business_phone VARCHAR(20), " +
            "fax VARCHAR(20), " +
            "cellular VARCHAR(20), " +
            "pager VARCHAR(20), " +
            "marital_status VARCHAR(20), " +
            "no_of_children INT, " +
            "annual_income DOUBLE, " +
            "photograph LONGBLOB)";
        stmt.execute(createTable);
        
        // Create stored procedure
        stmt.execute("DROP PROCEDURE IF EXISTS GetAvgMarriedIncome");
        String createProc = "CREATE PROCEDURE GetAvgMarriedIncome() " +
            "BEGIN " +
            "SELECT AVG(annual_income) as avg_income FROM customers WHERE marital_status = 'Married'; " +
            "END";
        stmt.execute(createProc);
        stmt.close();
    }

    public void addCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (name, home_address, home_phone, business_address, " +
            "business_phone, fax, cellular, pager, marital_status, no_of_children, annual_income, photograph) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        pstmt.setString(1, customer.getName());
        pstmt.setString(2, customer.getHomeAddress());
        pstmt.setString(3, customer.getHomePhone());
        pstmt.setString(4, customer.getBusinessAddress());
        pstmt.setString(5, customer.getBusinessPhone());
        pstmt.setString(6, customer.getFax());
        pstmt.setString(7, customer.getCellular());
        pstmt.setString(8, customer.getPager());
        pstmt.setString(9, customer.getMaritalStatus());
        pstmt.setInt(10, customer.getNoOfChildren());
        pstmt.setDouble(11, customer.getAnnualIncome());
        pstmt.setBytes(12, customer.getPhotograph());
        pstmt.executeUpdate();
        
        ResultSet rs = pstmt.getGeneratedKeys();
        if (rs.next()) {
            customer.setId(rs.getInt(1));
        }
        pstmt.close();
    }

    public void updateCustomer(Customer customer) throws SQLException {
        String sql = "UPDATE customers SET name=?, home_address=?, home_phone=?, business_address=?, " +
            "business_phone=?, fax=?, cellular=?, pager=?, marital_status=?, no_of_children=?, " +
            "annual_income=?, photograph=? WHERE id=?";
        
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, customer.getName());
        pstmt.setString(2, customer.getHomeAddress());
        pstmt.setString(3, customer.getHomePhone());
        pstmt.setString(4, customer.getBusinessAddress());
        pstmt.setString(5, customer.getBusinessPhone());
        pstmt.setString(6, customer.getFax());
        pstmt.setString(7, customer.getCellular());
        pstmt.setString(8, customer.getPager());
        pstmt.setString(9, customer.getMaritalStatus());
        pstmt.setInt(10, customer.getNoOfChildren());
        pstmt.setDouble(11, customer.getAnnualIncome());
        pstmt.setBytes(12, customer.getPhotograph());
        pstmt.setInt(13, customer.getId());
        pstmt.executeUpdate();
        pstmt.close();
    }

    public void deleteCustomer(int id) throws SQLException {
        String sql = "DELETE FROM customers WHERE id=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, id);
        pstmt.executeUpdate();
        pstmt.close();
    }

    public Customer findCustomerByName(String name) throws SQLException {
        String sql = "SELECT * FROM customers WHERE name LIKE ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, "%" + name + "%");
        ResultSet rs = pstmt.executeQuery();
        
        Customer customer = null;
        if (rs.next()) {
            customer = extractCustomer(rs);
        }
        rs.close();
        pstmt.close();
        return customer;
    }

    public List<Customer> getAllCustomers() throws SQLException {
        List<Customer> customers = new ArrayList<>();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM customers");
        
        while (rs.next()) {
            customers.add(extractCustomer(rs));
        }
        rs.close();
        stmt.close();
        return customers;
    }

    public double getAverageMarriedIncome() throws SQLException {
        CallableStatement cstmt = conn.prepareCall("{CALL GetAvgMarriedIncome()}");
        ResultSet rs = cstmt.executeQuery();
        double avg = 0;
        if (rs.next()) {
            avg = rs.getDouble("avg_income");
        }
        rs.close();
        cstmt.close();
        return avg;
    }

    private Customer extractCustomer(ResultSet rs) throws SQLException {
        Customer c = new Customer();
        c.setId(rs.getInt("id"));
        c.setName(rs.getString("name"));
        c.setHomeAddress(rs.getString("home_address"));
        c.setHomePhone(rs.getString("home_phone"));
        c.setBusinessAddress(rs.getString("business_address"));
        c.setBusinessPhone(rs.getString("business_phone"));
        c.setFax(rs.getString("fax"));
        c.setCellular(rs.getString("cellular"));
        c.setPager(rs.getString("pager"));
        c.setMaritalStatus(rs.getString("marital_status"));
        c.setNoOfChildren(rs.getInt("no_of_children"));
        c.setAnnualIncome(rs.getDouble("annual_income"));
        c.setPhotograph(rs.getBytes("photograph"));
        return c;
    }

    public void close() throws SQLException {
        if (conn != null) conn.close();
    }
}
