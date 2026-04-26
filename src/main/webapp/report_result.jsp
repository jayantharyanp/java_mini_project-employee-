<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.model.Employee, java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Report Results</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            margin: 0;
            padding: 20px;
        }
        
        .container {
            max-width: 1300px;
            margin: 30px auto;
            background: white;
            padding: 30px;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            animation: fadeIn 0.5s ease-in;
        }
        
        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translateY(-20px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }
        
        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 10px;
        }
        
        .report-title {
            text-align: center;
            color: #667eea;
            margin-bottom: 30px;
            font-size: 18px;
            padding: 10px;
            background: #f0f0f0;
            border-radius: 8px;
        }
        
        .stats {
            background: #e8f5e9;
            padding: 15px;
            border-radius: 10px;
            margin-bottom: 20px;
            text-align: center;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        
        th {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            font-weight: bold;
        }
        
        tr:hover {
            background: #f5f5f5;
        }
        
        .error {
            background: #f8d7da;
            color: #721c24;
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 20px;
            text-align: center;
        }
        
        .no-data {
            text-align: center;
            padding: 50px;
            color: #999;
            font-size: 18px;
        }
        
        .action-buttons {
            text-align: center;
            margin-top: 30px;
        }
        
        .btn {
            display: inline-block;
            padding: 12px 25px;
            margin: 0 10px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            text-decoration: none;
            border-radius: 8px;
            font-weight: bold;
            transition: transform 0.2s;
        }
        
        .btn:hover {
            transform: translateY(-2px);
        }
        
        .btn-secondary {
            background: #6c757d;
        }
        
        .salary {
            font-weight: bold;
            color: #28a745;
        }
        
        @media (max-width: 768px) {
            .container {
                padding: 15px;
            }
            table {
                font-size: 12px;
            }
            th, td {
                padding: 8px;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>📊 Report Results</h2>
        
        <% 
           String reportTitle = (String) request.getAttribute("reportTitle");
           List<Employee> employees = (List<Employee>) request.getAttribute("employees");
           String error = (String) request.getAttribute("error");
           SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
           
           if (error != null && !error.isEmpty()) { 
        %>
            <div class="error">❌ <%= error %></div>
        <% } else if (reportTitle != null) { %>
            <div class="report-title">
                📄 <%= reportTitle %>
            </div>
            
            <% if (employees != null && !employees.isEmpty()) { %>
                <div class="stats">
                    📊 Total Employees Found: <strong><%= employees.size() %></strong>
                </div>
                
                <table>
                    <thead>
                        <tr>
                            <th>Emp No</th>
                            <th>Employee Name</th>
                            <th>Date of Joining</th>
                            <th>Gender</th>
                            <th>Basic Salary</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (Employee e : employees) { %>
                            <tr>
                                <td><%= e.getEmpno() %></td>
                                <td><%= e.getEmpName() %></td>
                                <td><%= sdf.format(e.getDoj()) %></td>
                                <td><%= e.getGender() %></td>
                                <td class="salary">₹ <%= String.format("%,.2f", e.getBsalary()) %></td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } else { %>
                <div class="no-data">
                    📭 No employees match the selected criteria.
                </div>
            <% } %>
        <% } else { %>
            <div class="error">
                No report data available. Please go back and select a report.
            </div>
        <% } %>
        
        <div class="action-buttons">
            <a href="report_form.jsp" class="btn">📊 Generate Another Report</a>
            <a href="index.jsp" class="btn btn-secondary">🏠 Back to Main Menu</a>
        </div>
    </div>
</body>
</html>