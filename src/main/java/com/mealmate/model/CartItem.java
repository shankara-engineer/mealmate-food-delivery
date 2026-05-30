package com.mealmate.model;

public class CartItem {

    private int menuItemId;

    private int restaurantId;

    private String itemName;

    private double price;

    private int quantity;

    private String imageUrl;

    private double subtotal;

    public CartItem() {

    }

    public CartItem( int menuItemId, int restaurantId,String itemName,double price,  int quantity, String imageUrl) {
           
        this.menuItemId = menuItemId;
        this.restaurantId = restaurantId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
        this.imageUrl = imageUrl;
        calculateSubtotal();
    }

    public void calculateSubtotal() {

        subtotal = price * quantity;

    }

    public int getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(int menuItemId) {
        this.menuItemId = menuItemId;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        this.quantity = quantity;

        calculateSubtotal();
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public double getSubtotal() {
        return subtotal;
    }

}