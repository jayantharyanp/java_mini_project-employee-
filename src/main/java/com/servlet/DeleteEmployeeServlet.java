package com.servlet;

import com.dao.EmployeeDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/deleteEmployee")  // This replaces web.xml entry
public class DeleteEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String message = "";
        String messageType = "";
        
        try {
            int empno = Integer.parseInt(request.getParameter("empno"));
            EmployeeDAO dao = new EmployeeDAO();
            
            if (!dao.employeeExists(empno)) {
                message = "Employee with ID " + empno + " not found!";
                messageType = "error";
            } else {
                boolean success = dao.deleteEmployee(empno);
                
                if (success) {
                    message = "Employee deleted successfully! Employee ID: " + empno;
                    messageType = "success";
                } else {
                    message = "Failed to delete employee. Please try again!";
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
        request.getRequestDispatcher("empdelete.jsp").forward(request, response);
    }
}