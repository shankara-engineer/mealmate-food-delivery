<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>

<title>MealMate Login</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

	<div class="container">

		<div class="form-box">

			<h1>MealMate</h1>

			<p>Login To Continue</p>

			<form action="login" method="post">

				<input type="email" name="email" placeholder="Email" required>


				<input type="password" name="password" placeholder="Password" required>
					

				<button type="submit">Login</button>

			</form>

			<p>

				New User? <a href="register.jsp"> Register </a>

			</p>

		</div>

	</div>

</body>
</html>