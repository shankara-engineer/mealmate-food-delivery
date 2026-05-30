package com.mealmate.servlet;

import java.io.IOException;

import com.mealmate.daoimpl.MenuItemDAOImpl;
import com.mealmate.model.Cart;
import com.mealmate.model.CartItem;
import com.mealmate.model.MenuItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")

public class CartServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

		HttpSession session =request.getSession();

		Cart cart =(Cart) session.getAttribute("cart");

		if(cart == null) {

			cart = new Cart();
		}

		String action =request.getParameter("action");
				
		int menuItemId =Integer.parseInt(request.getParameter("menuItemId"));
				
		MenuItemDAOImpl menuItemDAOImpl =new MenuItemDAOImpl();
				

		MenuItem menuItem =menuItemDAOImpl.getMenuItemById(menuItemId);

				
			
		if(menuItem == null) {
			response.getWriter().println("Menu Item Not Found");			
			return;
		}

		int newRestaurantId =menuItem.getRestaurantId();
				
		
		 //  Restaurant Validation
		
		if(!cart.isEmpty()) {

			int existingRestaurantId =cart.getRestaurantId();
					
			if(existingRestaurantId != newRestaurantId) {

				cart = new Cart();

			}

		}

		
		 // ADD ITEM
		 

		if(action.equals("add")) {
			cart.setRestaurantId(newRestaurantId);

					
			CartItem cartItem =new CartItem();

					
			cartItem.setMenuItemId(menuItem.getMenuItemId());
					

			cartItem.setRestaurantId(menuItem.getRestaurantId());
					

			cartItem.setItemName(menuItem.getItemName());
					

			cartItem.setPrice(menuItem.getPrice());
	
			cartItem.setQuantity(1);

			cartItem.setImageUrl(menuItem.getImageUrl());

			cart.addItem(cartItem);

		}

		
		 //   UPDATE ITEM
		 

		else if(action.equals("update")) {

			int quantity =Integer.parseInt(request.getParameter("quantity"));
			cart.updateItem(menuItemId,quantity);
					
		}

		
		// DELETE ITEM
		 

		else if(action.equals("delete")) {

			cart.removeItem(menuItemId);

		}

		session.setAttribute("cart", cart);

		if(action.equals("add")) {

			response.sendRedirect("menu?restaurantId="+ newRestaurantId);
		}
		else {

			response.sendRedirect("cart.jsp");
				
		}

	}

}