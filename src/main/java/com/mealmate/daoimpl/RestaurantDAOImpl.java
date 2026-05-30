package com.mealmate.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mealmate.dao.RestaurantDAO;
import com.mealmate.model.Restaurant;
import com.mealmate.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

	private Connection connection;

	public RestaurantDAOImpl() {
		connection = DBConnection.getConnection();        
	}

	@Override
	public List<Restaurant> getAllRestaurants() {

		List<Restaurant> restaurants =new ArrayList<Restaurant>();


		String SELECT_QUERY ="SELECT * FROM restaurants WHERE is_active=true";


		try {

			PreparedStatement preparedStatement =connection.prepareStatement(SELECT_QUERY);

			ResultSet resultSet =preparedStatement.executeQuery();

			while(resultSet.next()) {

				Restaurant restaurant = new Restaurant();


				restaurant.setRestaurantId(resultSet.getInt("restaurant_id"));

				restaurant.setName( resultSet.getString("name"));

				restaurant.setCuisineType(resultSet.getString("cuisine_type"));

				restaurant.setDeliveryTime( resultSet.getInt("delivery_time"));

				restaurant.setRating(  resultSet.getDouble("rating"));

				restaurant.setImageUrl(resultSet.getString("image_url"));

				restaurants.add(restaurant);

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return restaurants;
	}

}