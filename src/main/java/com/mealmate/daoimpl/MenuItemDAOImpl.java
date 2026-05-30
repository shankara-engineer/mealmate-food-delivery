package com.mealmate.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mealmate.dao.MenuItemDAO;
import com.mealmate.model.MenuItem;
import com.mealmate.util.DBConnection;

public class MenuItemDAOImpl
implements MenuItemDAO {

	private Connection connection;

	public MenuItemDAOImpl() {

		connection =DBConnection.getConnection();

	}

	@Override
	public List<MenuItem>
	getMenuByRestaurantId(int restaurantId) {

		List<MenuItem> menuItems =new ArrayList<MenuItem>();

		String SELECT_QUERY ="SELECT * FROM menu_items WHERE restaurant_id=?";

		try {

			PreparedStatement preparedStatement = connection.prepareStatement(SELECT_QUERY);

			preparedStatement.setInt(1, restaurantId);

			ResultSet resultSet =preparedStatement.executeQuery();

			while(resultSet.next()) {

				MenuItem menuItem =new MenuItem();
					
				menuItem.setMenuItemId(resultSet.getInt("menu_item_id"));

				menuItem.setRestaurantId(resultSet.getInt("restaurant_id"));
						
				menuItem.setItemName(resultSet.getString("item_name"));

				menuItem.setDescription(resultSet.getString("description"));
				
				menuItem.setPrice(resultSet.getDouble("price"));
				
				menuItem.setCategory(resultSet.getString("category"));
						
				menuItem.setAvailable(resultSet.getBoolean("is_available"));
						
				menuItem.setImageUrl(resultSet.getString("image_url"));
						
				menuItem.setCreatedAt(resultSet.getTimestamp("created_at"));
				
				menuItem.setUpdatedAt(resultSet.getTimestamp("updated_at"));
						
				menuItems.add(menuItem);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return menuItems;
	}

	@Override
	public MenuItem getMenuItemById(int menuItemId) {

		MenuItem menuItem = null;

		String SELECT_QUERY ="SELECT * FROM menu_items WHERE menu_item_id=?";
				
		try {

			PreparedStatement preparedStatement =connection.prepareStatement(SELECT_QUERY);
			
			preparedStatement.setInt(1, menuItemId);

			ResultSet resultSet =preparedStatement.executeQuery();
			
			if(resultSet.next()) {

				menuItem = new MenuItem();

				menuItem.setMenuItemId(resultSet.getInt("menu_item_id"));
						
				menuItem.setRestaurantId(resultSet.getInt("restaurant_id"));
						
				menuItem.setItemName(resultSet.getString("item_name"));
					
				menuItem.setDescription(resultSet.getString("description"));
						
				menuItem.setPrice(resultSet.getDouble("price"));
						
				menuItem.setCategory(resultSet.getString("category"));
						
				menuItem.setAvailable(resultSet.getBoolean("is_available"));
						
				menuItem.setImageUrl(resultSet.getString("image_url"));

			
				menuItem.setCreatedAt(resultSet.getTimestamp("created_at"));
						
				menuItem.setUpdatedAt(resultSet.getTimestamp("updated_at"));

					
			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return menuItem;
	}
}