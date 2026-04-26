package com.servlet;

import com.dao.EmployeeDAO;
import com.model.Employee;
import java.io.IOException;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException, NumberFormatException {
        
        String message = "";
        String messageType = "";
        String debugInfo = "";
        
        try {
            // Get and validate parameters
            String empnoStr = request.getParameter("empno");
            String empName = request.getParameter("empName");
            String dojStr = request.getParameter("doj");
            String gender = request.getParameter("gender");
            String salaryStr = request.getParameter("salary");
            
            // Debug: Print received parameters
            System.out.println("=== Add Employee Debug ===");
            System.out.println("Emp No: " + empnoStr);
            System.out.println("Name: " + empName);
            System.out.println("DOJ: " + dojStr);
            System.out.println("Gender: " + gender);
            System.out.println("Salary: " + salaryStr);
            
            // Validate inputs
            if (empnoStr == null || empnoStr.trim().isEmpty()) {
                throw new Exception("Employee Number is required");
            }
            if (empName == null || empName.trim().isEmpty()) {
                throw new Exception("Employee Name is required");
            }
            if (dojStr == null || dojStr.trim().isEmpty()) {
                throw new Exception("Date of Joining is required");
            }
            if (gender == null || gender.trim().isEmpty()) {
                throw new Exception("Gender is required");
            }
            if (salaryStr == null || salaryStr.trim().isEmpty()) {
                throw new Exception("Salary is required");
            }
            
            int empno = Integer.parseInt(empnoStr);
            Date doj = Date.valueOf(dojStr);
            double salary = Double.parseDouble(salaryStr);
            
            Employee emp = new Employee(empno, empName, doj, gender, salary);
            EmployeeDAO dao = new EmployeeDAO();
            
            // Check if employee exists
            if (dao.employeeExists(empno)) {
                message = "Employee with ID " + empno + " already exists!";
                messageType = "error";
                debugInfo = "Employee ID already in database";
            } else {
                boolean success = dao.addEmployee(emp);
                
                if (success) {
                    message = "Employee added successfully! Employee ID: " + empno;
                    messageType = "success";
                    debugInfo = "Database insert successful";
                } else {
                    message = "Failed to add employee. Please check database connection!";
                    messageType = "error";
                    debugInfo = "Database insert failed";
                }
            }
            
        } catch (IllegalArgumentException e) {
            message = "Invalid date format! Please use YYYY-MM-DD format.";
            messageType = "error";
            debugInfo = "Date parsing error: " + e.getMessage();
            e.printStackTrace();
        } catch (Exception e) {
            message = "Error: " + e.getMessage();
            messageType = "error";
            debugInfo = "General error: " + e.getMessage();
            e.printStackTrace();
        }
        
        // Set attributes
        request.setAttribute("message", message);
        request.setAttribute("messageType", messageType);
        request.setAttribute("debugInfo", debugInfo);
        
        // Forward to JSP
        request.getRequestDispatcher("empadd.jsp").forward(request, response);
    }
}