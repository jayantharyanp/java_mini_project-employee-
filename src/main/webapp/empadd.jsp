<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Employee</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            margin: 0;
            padding: 20px;
        }
        
        .container {
            max-width: 550px;
            margin: 50px auto;
            background: white;
            padding: 35px;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
        }
        
        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 25px;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #555;
        }
        
        input, select {
            width: 100%;
            padding: 12px;
            border: 2px solid #ddd;
            border-radius: 8px;
            font-size: 14px;
            box-sizing: border-box;
        }
        
        input:focus, select:focus {
            outline: none;
            border-color: #667eea;
        }
        
        button {
            width: 100%;
            padding: 14px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 16px;
            font-weight: bold;
        }
        
        button:hover {
            transform: translateY(-2px);
        }
        
        .message {
            padding: 12px;
            margin-bottom: 20px;
            border-radius: 8px;
            text-align: center;
        }
        
        .success {
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        
        .error {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        
        .debug {
            background: #e2e3e5;
            color: #383d41;
            padding: 10px;
            border-radius: 8px;
            margin-top: 20px;
            font-size: 12px;
            font-family: monospace;
            display: none; /* Hidden by default, shows only when there's an error */
        }
        
        .back-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            color: #667eea;
            text-decoration: none;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>➕ Add New Employee</h2>
        
        <% 
           String message = (String) request.getAttribute("message");
           String messageType = (String) request.getAttribute("messageType");
           String debugInfo = (String) request.getAttribute("debugInfo");
           
           if (message != null && !message.isEmpty()) { 
        %>
            <div class="message <%= messageType %>">
                <%= message %>
            </div>
        <% } %>
        
        <% if (debugInfo != null && !debugInfo.isEmpty() && "error".equals(messageType)) { %>
            <div class="debug" style="display: block;">
                <strong>Debug Info:</strong> <%= debugInfo %>
            </div>
        <% } %>
        
        <form action="addEmployee" method="post">
            <div class="form-group">
                <label>Employee Number: *</label>
                <input type="number" name="empno" required placeholder="Enter unique employee number">
            </div>
            
            <div class="form-group">
                <label>Employee Name: *</label>
                <input type="text" name="empName" required placeholder="Enter full name">
            </div>
            
            <div class="form-group">
                <label>Date of Joining: *</label>
                <input type="date" name="doj" required placeholder="YYYY-MM-DD">
                <small>Format: YYYY-MM-DD (e.g., 2024-01-15)</small>
            </div>
            
            <div class="form-group">
                <label>Gender: *</label>
                <select name="gender" required>
                    <option value="">Select Gender</option>
                    <option value="Male">Male</option>
                    <option value="Female">Female</option>
                </select>
            </div>
            
            <div class="form-group">
                <label>Basic Salary (₹): *</label>
                <input type="number" step="0.01" name="salary" required placeholder="Enter salary amount">
            </div>
            
            <button type="submit">➕ Add Employee</button>
        </form>
        
        <a href="index.jsp" class="back-link">← Back to Main Menu</a>
    </div>
</body>
</html>