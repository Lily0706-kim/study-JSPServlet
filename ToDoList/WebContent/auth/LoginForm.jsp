<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Login</title>
</head>
<body>
	<h2>User Login</h2>
	<form action = "login.do" method = "post">
		E-mail 	 : <input type = "text" name = "email"><br>
		PassWord : <input type = "password" name = "password"><br>
		<input type = "submit" value = "login">
	</form>
</body>
</html>