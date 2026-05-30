package com.mealmate.model;

public class Restaurant {

    private int restaurantId;

    private int adminId;

    private String name;

    private String address;

    private String phoneNumber;

    private String cuisineType;

    private int deliveryTime;

    private double rating;

    private boolean isActive;

    private String imageUrl;

	public Restaurant() {
		super();
	}

	public Restaurant(int restaurantId, int adminId, String name, String address, String phoneNumber,
			String cuisineType, int deliveryTime, double rating, boolean isActive, String imageUrl) {
		super();
		this.restaurantId = restaurantId;
		this.adminId = adminId;
		this.name = name;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.cuisineType = cuisineType;
		this.deliveryTime = deliveryTime;
		this.rating = rating;
		this.isActive = isActive;
		this.imageUrl = imageUrl;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public int getAdminId() {
		return adminId;
	}

	public void setAdminId(int adminId) {
		this.adminId = adminId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getCuisineType() {
		return cuisineType;
	}

	public void setCuisineType(String cuisineType) {
		this.cuisineType = cuisineType;
	}

	public int getDeliveryTime() {
		return deliveryTime;
	}

	public void setDeliveryTime(int deliveryTime) {
		this.deliveryTime = deliveryTime;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	@Override
	public String toString() {
		return "Restaurant [restaurantId=" + restaurantId + ", adminId=" + adminId + ", name=" + name + ", address="
				+ address + ", phoneNumber=" + phoneNumber + ", cuisineType=" + cuisineType + ", deliveryTime="
				+ deliveryTime + ", rating=" + rating + ", isActive=" + isActive + ", imageUrl=" + imageUrl + "]";
	}

    

}