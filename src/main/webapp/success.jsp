<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Order Success</title>
<link rel="stylesheet"
      href="<%=request.getContextPath()%>/style.css">
 
</head>
<body>

	<div class="success-container">

		<div class="success-card">

			<div class="success-icon">✓</div>
         
			<h1>Order Placed Successfully!</h1>

			<p>Your food is being prepared and will arrive soon.</p>

			<a href="home">
				<button class="success-btn">Continue Shopping</button>
			</a>

		</div>

	</div>

</body>
</html>