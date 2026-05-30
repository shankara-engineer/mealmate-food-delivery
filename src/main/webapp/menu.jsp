<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.mealmate.model.MenuItem"%>

<!DOCTYPE html>
<html lang="en">

<head>

<title>MealMate Menu</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

	<nav>

		<h2>MealMate</h2>

		<ul>

			<li><a href="home"> Home </a>
			<li><a href="cart.jsp"> Cart </a></li>

		</ul>

	</nav>

	<header class="hero">

		<h1>Restaurant Menu</h1>

		<p>Delicious food delivered fast</p>

	</header>

	<section class="restaurant-section">

	<% List<MenuItem> menuItems =(List<MenuItem>)request.getAttribute("menuItems");

      for(MenuItem menuItem : menuItems) {

    %>

		<div class="card">

			<img src="<%= menuItem.getImageUrl() %>">

			<h3>

				<%= menuItem.getItemName() %>

			</h3>

			<p>

				<%= menuItem.getDescription() %>

			</p>

			<p>

				Category:
				<%= menuItem.getCategory() %>

			</p>

			<p>

				Price: ₹<%= menuItem.getPrice() %>

			</p>

			<form action="cart" method="post">

				<input type="hidden" name="menuItemId" value="<%= menuItem.getMenuItemId() %>"> <input
					type="hidden" name="action" value="add">
				<button type="submit">Add To Cart</button>

			</form>

		</div>

		<%

}

%>

	</section>

</body>

</html>