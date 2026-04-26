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

@WebServlet("/updateEmployee")  // This replaces web.xml entry
public class UpdateEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String message = "";
        String messageType = "";
        
        try {
            int empno = Integer.parseInt(request.getParameter("empno"));
            String empName = request.getParameter("empName");
            Date doj = Date.valueOf(request.getParameter("doj"));
            String gender = request.getParameter("gender");
            double salary = Double.parseDouble(request.getParameter("salary"));
            
            Employee emp = new Employee(empno, empName, doj, gender, salary);
            EmployeeDAO dao = new EmployeeDAO();
            
            if (!dao.employeeExists(empno)) {
                message = "Employee with ID " + empno + " not found!";
                messageType = "error";
            } else {
                boolean success = dao.updateEmployee(emp);
                
                if (success) {
                    message = "Employee updated successfully! Employee ID: " + empno;
                    messageType = "success";
                } else {
                    message = "Failed to update employee. Please try again!";
                    messageType = "error";
                }
            }
            
        } catch (Exception e) {
            message = "Error: " + e.getMessage();
            messageType = "error";
            e.printStackTrace();
        }
        
        request.setAttribute("message", message);
        request.setAttribute("messageType", messageType);
        request.getRequestDispatcher("empupdate.jsp").forward(request, response);
    }
}