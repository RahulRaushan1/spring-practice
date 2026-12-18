<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Details</title>
</head>
<body>
    <form action="employee" method ="post" >
       <h2>Insert Employee Details</h2>
     
       Name : <input type="text" name="name"  placeholder="Name" required > <br><br>
       Department :<input type="text" name="dept"  placeholder="Department"  required > <br><br>
       Salary :<input type="number" name="salary"  placeholder="Salary" step="0.01" required > <br><br>
       <input type ="submit" value="Insert Employee">
    </form>
    
</body>
</html>