<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.mealmate.model.Cart"%>
<%@ page import="com.mealmate.model.CartItem"%>
<%@ page import="java.util.Collection"%>
<%

Cart cart =(Cart) session.getAttribute("cart");

int restaurantId = 0;

if(cart != null){

    restaurantId =cart.getRestaurantId();
           
}

String menuLink = "home";

if(restaurantId != 0){

    menuLink ="menu?restaurantId="+restaurantId;
            
}

%>
<!DOCTYPE html>
<html lang="en">

<head>

<title>Cart</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

	<nav>

		<h2>MealMate</h2>

		<ul>

			<li><a href="home"> Home </a></li>
			<li><a href="<%= menuLink %>"> Back To Menu </a></li>
		</ul>

	</nav>

	<div class="cart-container">

		<%

		if (cart == null || cart.isEmpty()) {
		%>

		<h2>Your Cart Is Empty</h2>

		<%
		} else {

		Collection<CartItem> items = cart.getItems();
		%>

		<table class="cart-table">

			<tr>

				<th>Image</th>

				<th>Item</th>

				<th>Price</th>

				<th>Quantity</th>

				<th>Subtotal</th>

				<th>Update</th>

				<th>Delete</th>

			</tr>

			<%
			for (CartItem item : items) {
			%>

			<tr>

				<td><img src="<%=item.getImageUrl()%>" width="100" height="100"></td>

				<td><%=item.getItemName()%></td>

				<td>₹<%=item.getPrice()%>

				</td>

				<td>

					<form action="cart" method="post">
						<input type="hidden" name="menuItemId"value="<%=item.getMenuItemId()%>">
						<input type="hidden"name="action" value="update"> 
						<input type="number"name="quantity" value="<%=item.getQuantity()%>" min="1">
							
				</td>

				<td>₹<%=item.getSubtotal()%>

				</td>

				<td>

					<button type="submit" class="cart-btn">Update</button>

					</form>

				</td>

				<td>

					<form action="cart" method="post">

						<input type="hidden" name="menuItemId"value="<%=item.getMenuItemId()%>">
						 <input type="hidden" name="action" value="delete">
						<button type="submit" class="cart-btn">Delete</button>

					</form>

				</td>

			</tr>

			<%
			}
			%>

		</table>

		<div class="total-section">

			<h2>

				Total Price : ₹<%=cart.getTotalPrice()%>

			</h2>

			<form action="checkout" method="post">
				<button class="checkout-btn" type="submit">Proceed ToCheckout</button>
			</form>

		</div>

		<%
		}
		%>

	</div>

</body>

</html>