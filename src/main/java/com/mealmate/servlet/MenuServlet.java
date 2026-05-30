package com.mealmate.servlet;

import java.io.IOException;
import java.util.List;

import com.mealmate.daoimpl.MenuItemDAOImpl;
import com.mealmate.model.MenuItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")

public class MenuServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

		int restaurantId =Integer.parseInt(request.getParameter("restaurantId"));
				
											
		MenuItemDAOImpl menuItemDAOImpl =new MenuItemDAOImpl();
				
		List<MenuItem> menuItems =menuItemDAOImpl.getMenuByRestaurantId(restaurantId);
				
		request.setAttribute("menuItems", menuItems);

		request.getRequestDispatcher("menu.jsp").forward(request, response);
				
		

	}

}