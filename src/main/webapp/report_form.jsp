<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Generate Reports</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            margin: 0;
            padding: 20px;
        }
        
        .container {
            max-width: 800px;
            margin: 50px auto;
            background: white;
            padding: 35px;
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
        
        .subtitle {
            text-align: center;
            color: #666;
            margin-bottom: 30px;
        }
        
        .report-card {
            background: #f8f9fa;
            border-radius: 15px;
            padding: 25px;
            margin-bottom: 25px;
            border-left: 5px solid;
            transition: transform 0.3s;
        }
        
        .report-card:hover {
            transform: translateX(5px);
        }
        
        .report-card h3 {
            margin-top: 0;
            margin-bottom: 15px;
        }
        
        .report-1 { border-left-color: #3498db; }
        .report-2 { border-left-color: #2ecc71; }
        .report-3 { border-left-color: #e74c3c; }
        
        .form-group {
            margin-bottom: 15px;
        }
        
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #555;
        }
        
        input, select {
            padding: 10px;
            border: 2px solid #ddd;
            border-radius: 8px;
            font-size: 14px;
            width: 200px;
        }
        
        button {
            padding: 10px 25px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-weight: bold;
            transition: transform 0.2s;
        }
        
        button:hover {
            transform: translateY(-2px);
        }
        
        .back-link {
            display: block;
            text-align: center;
            margin-top: 30px;
            color: #667eea;
            text-decoration: none;
            font-weight: bold;
        }
        
        .back-link:hover {
            text-decoration: underline;
        }
        
        hr {
            margin: 20px 0;
            border: none;
            border-top: 2px solid #eee;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>📊 Employee Reports</h2>
        <div class="subtitle">Generate customized reports from employee database</div>
        
        <!-- Report 1: Name Start Letter -->
        <div class="report-card report-1">
            <h3>📝 Report 1: Employees by Name Starting Letter</h3>
            <form action="reports" method="post">
                <input type="hidden" name="reportType" value="nameStart">
                <div class="form-group">
                    <label>Starting Letter:</label>
                    <input type="text" name="letter" maxlength="1" pattern="[A-Za-z]" 
                           placeholder="Enter a letter" required>
                </div>
                <button type="submit">Generate Report</button>
            </form>
        </div>
        
        <!-- Report 2: Service Years -->
        <div class="report-card report-2">
            <h3>⏰ Report 2: Employees by Years of Service</h3>
            <form action="reports" method="post">
                <input type="hidden" name="reportType" value="serviceYears">
                <div class="form-group">
                    <label>Minimum Years of Service:</label>
                    <input type="number" name="years" min="0" step="1" 
                           placeholder="Enter years" required>
                </div>
                <button type="submit">Generate Report</button>
            </form>
        </div>
        
        <!-- Report 3: Salary Range -->
        <div class="report-card report-3">
            <h3>💰 Report 3: Employees by Salary</h3>
            <form action="reports" method="post">
                <input type="hidden" name="reportType" value="salary">
                <div class="form-group">
                    <label>Minimum Salary (₹):</label>
                    <input type="number" name="minSalary" min="0" step="1000" 
                           placeholder="Enter minimum salary" required>
                </div>
                <button type="submit">Generate Report</button>
            </form>
        </div>
        
        <a href="index.jsp" class="back-link">← Back to Main Menu</a>
    </div>
</body>
</html>