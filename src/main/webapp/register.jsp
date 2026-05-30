<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>

<title>MealMate Register</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

	<div class="container">

		<div class="form-box">

			<h1>MealMate</h1>

			<p>Create Your Account</p>

			<form action="register" method="post">

				<input type="text" name="fullName" placeholder="Full Name" required>

				<input type="text" name="username" placeholder="Username" required>

				<input type="email" name="email" placeholder="Email" required>


				<input type="text" name="phoneNumber" placeholder="Phone Number"
					required>


				<textarea name="address" placeholder="Address" required></textarea>


				<input type="password" name="password" placeholder="Password"
					required>


				<button type="submit">Register</button>

			</form>

			<p>
				Already have account? <a href="login.jsp"> Login </a>

			</p>

		</div>

	</div>

</body>
</html>