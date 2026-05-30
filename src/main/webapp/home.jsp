<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.mealmate.model.Restaurant"%>
<%@ page import="com.mealmate.model.User"%>

<%
User user =
(User) session.getAttribute("loggedInUser");
%>
<!DOCTYPE html>
<html lang="en">

<head>

<title>MealMate</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

	<nav>

		<h2>MealMate</h2>
		<ul>

    <li><a href="home">Home</a></li>

    <li><a href="cart.jsp">Cart</a></li>

  <%if(user == null){%>

    <li><a href="login.jsp">Login</a></li>

    <li><a href="register.jsp">Register</a></li>

  <%
  }

else{ %>

    <li>Welcome,<%= user.getFullName() %>   </li>

    <li><a href="logout">Logout</a></li>
 
<%

}

%> 

</ul>

	</nav>

	<header class="hero">

		<h1>Order Food Anytime</h1>

		<p>Fast Delivery At Your Doorstep</p>

	</header>

	<section class="restaurant-section">

		<%

List<Restaurant> restaurants =(List<Restaurant>)request.getAttribute("restaurants");

for(Restaurant restaurant : restaurants) {

%>

		<div class="card">

			<img src="<%= restaurant.getImageUrl() %>">

			<h3><%= restaurant.getName() %>	</h3>

			<p><%= restaurant.getCuisineType() %></p>
		
			<p>Delivery Time:<%= restaurant.getDeliveryTime() %>mins</p>
				
			<p>Rating:<%= restaurant.getRating() %></p>
			
			<a href="menu?restaurantId=<%=restaurant.getRestaurantId()%>"><button>View Menu</button></a>
				
		</div>

		<%

}

%>

	</section>

</body>
</html>