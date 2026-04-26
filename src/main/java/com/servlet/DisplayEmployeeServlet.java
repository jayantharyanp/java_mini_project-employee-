package com.servlet;

import com.dao.EmployeeDAO;
import com.model.Employee;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/displayEmployee")  // This replaces web.xml entry
public class DisplayEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String empnoParam = request.getParameter("empno");
        EmployeeDAO dao = new EmployeeDAO();
        
        try {
            if (empnoParam != null && !empnoParam.trim().isEmpty()) {
                int empno = Integer.parseInt(empnoParam);
                Employee emp = dao.getEmployeeById(empno);
                
                if (emp != null) {
                    request.setAttribute("employee", emp);
                } else {
                    request.setAttribute("error", "Employee with ID " + empno + " not found!");
                }
            } else {
                List<Employee> employees = dao.getAllEmployees();
                request.setAttribute("employees", employees);
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid employee number format!");
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            e.printStackTrace();
        }
        
        request.getRequestDispatcher("empdisplay.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}