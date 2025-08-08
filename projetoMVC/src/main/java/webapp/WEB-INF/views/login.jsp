<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<title>Login</title>
	</head>
	<body>
		<h2>Formulário de login</h2>
		<p style="color:red;">${error}</p>
		
		<form action="login" method = "post">
			<label for="username">Usuário:</label><br>
			<input type="text" id="username" name = "username"><br><br>
			
			<label for="password">Senha:</label><br>
			<input type="password" id="password" name = "password"><br><br>
		</form>
	</body>
</html>