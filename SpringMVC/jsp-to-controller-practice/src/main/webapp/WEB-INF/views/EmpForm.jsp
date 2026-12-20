<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Form</title>
</head>
<body>
	<form action="empResult" method="post">
		<input type="text" name="ename" placeholder="Emp Name"> <br><br> 
		<input type="text" name="eid" placeholder="Emp Id"> <br><br> 
		<input type="number" name="esalary" placeholder="Emp Salary"> <br><br> 
		<input type="text" name="edept" placeholder="Emp Department">
		<button type="submit">Submit</button>
	</form>
</body>
</html>