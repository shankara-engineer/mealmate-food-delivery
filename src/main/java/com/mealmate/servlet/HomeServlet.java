package com.mealmate.servlet;

import java.io.IOException;
import java.util.List;

import com.mealmate.daoimpl.RestaurantDAOImpl;
import com.mealmate.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {
				
		RestaurantDAOImpl restaurantDAOImpl =new RestaurantDAOImpl();
		List<Restaurant> restaurants =restaurantDAOImpl.getAllRestaurants();			
		request.setAttribute("restaurants",restaurants);
		request.getRequestDispatcher("home.jsp").forward(request, response);

	}

}