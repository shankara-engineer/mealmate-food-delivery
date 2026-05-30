package com.mealmate.dao;

import java.util.List;

import com.mealmate.model.MenuItem;

public interface MenuItemDAO {

    List<MenuItem> getMenuByRestaurantId(int restaurantId);
    
    MenuItem getMenuItemById(int menuItemId);

}