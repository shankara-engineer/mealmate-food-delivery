package com.mealmate.model;

public class OrderItem {

    private int orderItemId;

    private int orderId;

    private int menuItemId;

    private int quantity;

    private double itemPrice;

    private double subtotal;

    public OrderItem() {

    }

    public OrderItem(int orderItemId, int orderId,int menuItemId,int quantity,double itemPrice, double subtotal) {
            
        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.menuItemId = menuItemId;
        this.quantity = quantity;
        this.itemPrice = itemPrice;
        this.subtotal = subtotal;
    }

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(int menuItemId) {
        this.menuItemId = menuItemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        this.quantity = quantity;

        calculateSubtotal();

    }

    public double getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(double itemPrice) {

        this.itemPrice = itemPrice;

        calculateSubtotal();

    }

    public double getSubtotal() {
        return subtotal;
    }

    private void calculateSubtotal() {

        subtotal = quantity * itemPrice;

    }

}