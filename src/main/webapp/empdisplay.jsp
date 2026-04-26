<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.model.Employee, java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Display Employees</title>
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
            margin-bottom: 25px;
        }
        
        .search-box {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 25px;
            text-align: center;
        }
        
        .search-box form {
            display: inline-flex;
            gap: 10px;
            align-items: center;
        }
        
        .search-box input {
            padding: 10px 15px;
            width: 250px;
            border: 2px solid #ddd;
            border-radius: 8px;
            font-size: 14px;
        }
        
        .search-box button {
            padding: 10px 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-weight: bold;
        }
        
        .view-all {
            text-align: center;
            margin-top: 10px;
        }
        
        .view-all a {
            color: #667eea;
            text-decoration: none;
            font-weight: bold;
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
        
        .back-link {
            display: block;
            text-align: center;
            margin-top: 30px;
            color: #667eea;
            text-decoration: none;
            font-weight: bold;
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
            .search-box form {
                flex-direction: column;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>📋 Employee Records</h2>
        
        <div class="search-box">
            <form action="displayEmployee" method="get">
                <input type="number" name="empno" placeholder="Enter Employee Number">
                <button type="submit">🔍 Search</button>
            </form>
        </div>
        
        <div class="view-all">
            <a href="displayEmployee">📋 View All Employees</a>
        </div>
        
        <% 
           String error = (String) request.getAttribute("error");
           Employee emp = (Employee) request.getAttribute("employee");
           List<Employee> employees = (List<Employee>) request.getAttribute("employees");
           SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
           
           if (error != null && !error.isEmpty()) { 
        %>
            <div class="error">❌ <%= error %></div>
        <% } else if (emp != null) { %>
            <h3>Employee Details</h3>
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
                    <tr>
                        <td><%= emp.getEmpno() %></td>
                        <td><%= emp.getEmpName() %></td>
                        <td><%= sdf.format(emp.getDoj()) %></td>
                        <td><%= emp.getGender() %></td>
                        <td class="salary">₹ <%= String.format("%,.2f", emp.getBsalary()) %></td>
                    </tr>
                </tbody>
            </table>
        <% } else if (employees != null && !employees.isEmpty()) { %>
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
            
            <div style="margin-top: 20px; text-align: right; color: #666;">
                Total Employees: <strong><%= employees.size() %></strong>
            </div>
        <% } else if (employees != null) { %>
            <div class="no-data">
                📭 No employees found in the database.
            </div>
        <% } %>
        
        <a href="index.jsp" class="back-link">← Back to Main Menu</a>
    </div>
</body>
</html>