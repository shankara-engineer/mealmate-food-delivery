package com.mealmate.model;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {

    private Map<Integer,CartItem> items;
    private int restaurantId;
    
    public Cart() {

        items =  new LinkedHashMap<Integer, CartItem>();
              

    }
    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public void addItem(CartItem item) {

        int itemId = item.getMenuItemId();
               
        if(items.containsKey(itemId)) {

            CartItem existingItem =items.get(itemId);
                    
            existingItem.setQuantity(existingItem.getQuantity() + 1);
                 
        }
        else {

            items.put(itemId, item);

        }

    }

    public void updateItem( int itemId,  int quantity) {
           
        if(items.containsKey(itemId)) {

            if(quantity <= 0) {

                items.remove(itemId);

            }
            else {

                items.get(itemId).setQuantity(quantity);
                
            }

        }

    }

    public void removeItem(int itemId) {

        items.remove(itemId);

    }

    public Collection<CartItem> getItems() {

        return items.values();

    }

    public double getTotalPrice() {

        double total = 0;

        for(CartItem item : items.values()) {

            total += item.getSubtotal();

        }

        return total;
    }

    public boolean isEmpty() {

        return items.isEmpty();

    }

    public void clearCart() {

        items.clear();
        restaurantId=0;

    }

}