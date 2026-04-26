package com.dao;

import com.model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    // Update these credentials
    private static final String URL = "jdbc:mysql://localhost:3306/employeedb?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USERNAME = "root";  // Your MySQL username
    private static final String PASSWORD = "root123";  // Your MySQL password - CHANGE THIS!
    
    // Get database connection
    private Connection getConnection() throws SQLException, ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected successfully!"); // Debug message
            return conn;
        } catch (SQLException e) {
            System.err.println("Connection failed: " + e.getMessage());
            throw e;
        }
    }
    
    // Add Employee with detailed error messages
    public boolean addEmployee(Employee emp) {
        String query = "INSERT INTO Employee (Empno, EmpName, DoJ, Gender, Bsalary) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(query);
            
            pstmt.setInt(1, emp.getEmpno());
            pstmt.setString(2, emp.getEmpName());
            pstmt.setDate(3, emp.getDoj());
            pstmt.setString(4, emp.getGender());
            pstmt.setDouble(5, emp.getBsalary());
            
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Rows affected: " + rowsAffected); // Debug message
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("SQL Error Code: " + e.getErrorCode());
            System.err.println("SQL Error Message: " + e.getMessage());
            e.printStackTrace();
            return false;
        } catch (ClassNotFoundException e) {
            System.err.println("Driver not found: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            // Close resources
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // Check if employee exists
    public boolean employeeExists(int empno) {
        String query = "SELECT 1 FROM Employee WHERE Empno=?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, empno);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
            
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error checking employee: " + e.getMessage());
            return false;
        }
    }
    
    // Get employee by ID
    public Employee getEmployeeById(int empno) {
        String query = "SELECT * FROM Employee WHERE Empno=?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, empno);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Employee emp = new Employee();
                emp.setEmpno(rs.getInt("Empno"));
                emp.setEmpName(rs.getString("EmpName"));
                emp.setDoj(rs.getDate("DoJ"));
                emp.setGender(rs.getString("Gender"));
                emp.setBsalary(rs.getDouble("Bsalary"));
                return emp;
            }
            
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return null;
    }
    
    // Get all employees
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String query = "SELECT * FROM Employee ORDER BY Empno";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmpno(rs.getInt("Empno"));
                emp.setEmpName(rs.getString("EmpName"));
                emp.setDoj(rs.getDate("DoJ"));
                emp.setGender(rs.getString("Gender"));
                emp.setBsalary(rs.getDouble("Bsalary"));
                employees.add(emp);
            }
            
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return employees;
    }
    
    // Update employee
    public boolean updateEmployee(Employee emp) {
        String query = "UPDATE Employee SET EmpName=?, DoJ=?, Gender=?, Bsalary=? WHERE Empno=?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, emp.getEmpName());
            pstmt.setDate(2, emp.getDoj());
            pstmt.setString(3, emp.getGender());
            pstmt.setDouble(4, emp.getBsalary());
            pstmt.setInt(5, emp.getEmpno());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
            return false;
        }
    }
    
    // Delete employee
    public boolean deleteEmployee(int empno) {
        String query = "DELETE FROM Employee WHERE Empno=?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, empno);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
            return false;
        }
    }
    
    // Report methods
    public List<Employee> getEmployeesByNameStart(String letter) {
        List<Employee> employees = new ArrayList<>();
        String query = "SELECT * FROM Employee WHERE EmpName LIKE ? ORDER BY EmpName";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, letter + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmpno(rs.getInt("Empno"));
                emp.setEmpName(rs.getString("EmpName"));
                emp.setDoj(rs.getDate("DoJ"));
                emp.setGender(rs.getString("Gender"));
                emp.setBsalary(rs.getDouble("Bsalary"));
                employees.add(emp);
            }
            
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return employees;
    }
    
    public List<Employee> getEmployeesByServiceYears(int years) {
        List<Employee> employees = new ArrayList<>();
        String query = "SELECT * FROM Employee WHERE TIMESTAMPDIFF(YEAR, DoJ, CURDATE()) >= ? ORDER BY DoJ";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, years);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmpno(rs.getInt("Empno"));
                emp.setEmpName(rs.getString("EmpName"));
                emp.setDoj(rs.getDate("DoJ"));
                emp.setGender(rs.getString("Gender"));
                emp.setBsalary(rs.getDouble("Bsalary"));
                employees.add(emp);
            }
            
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return employees;
    }
    
    public List<Employee> getEmployeesBySalary(double minSalary) {
        List<Employee> employees = new ArrayList<>();
        String query = "SELECT * FROM Employee WHERE Bsalary > ? ORDER BY Bsalary DESC";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setDouble(1, minSalary);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmpno(rs.getInt("Empno"));
                emp.setEmpName(rs.getString("EmpName"));
                emp.setDoj(rs.getDate("DoJ"));
                emp.setGender(rs.getString("Gender"));
                emp.setBsalary(rs.getDouble("Bsalary"));
                employees.add(emp);
            }
            
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return employees;
    }
}