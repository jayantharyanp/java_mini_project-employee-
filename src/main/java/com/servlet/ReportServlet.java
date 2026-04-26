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

@WebServlet("/reports")  // This replaces web.xml entry
public class ReportServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String reportType = request.getParameter("reportType");
        EmployeeDAO dao = new EmployeeDAO();
        List<Employee> employees = null;
        String reportTitle = "";
        String error = null;
        
        try {
            switch (reportType) {
                case "nameStart":
                    String letter = request.getParameter("letter");
                    if (letter != null && !letter.trim().isEmpty()) {
                        employees = dao.getEmployeesByNameStart(letter.toUpperCase());
                        reportTitle = "Employees whose names start with '" + letter.toUpperCase() + "'";
                    } else {
                        error = "Please enter a letter!";
                    }
                    break;
                    
                case "serviceYears":
                    String yearsStr = request.getParameter("years");
                    if (yearsStr != null && !yearsStr.trim().isEmpty()) {
                        int years = Integer.parseInt(yearsStr);
                        employees = dao.getEmployeesByServiceYears(years);
                        reportTitle = "Employees with " + years + " or more years of service";
                    } else {
                        error = "Please enter number of years!";
                    }
                    break;
                    
                case "salary":
                    String salaryStr = request.getParameter("minSalary");
                    if (salaryStr != null && !salaryStr.trim().isEmpty()) {
                        double minSalary = Double.parseDouble(salaryStr);
                        employees = dao.getEmployeesBySalary(minSalary);
                        reportTitle = "Employees earning more than ₹" + String.format("%,.2f", minSalary);
                    } else {
                        error = "Please enter minimum salary!";
                    }
                    break;
                    
                default:
                    error = "Invalid report type!";
            }
            
            request.setAttribute("employees", employees);
            request.setAttribute("reportTitle", reportTitle);
            request.setAttribute("error", error);
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid number format!");
        } catch (Exception e) {
            request.setAttribute("error", "Error generating report: " + e.getMessage());
            e.printStackTrace();
        }
        
        request.getRequestDispatcher("report_result.jsp").forward(request, response);
    }
}