package com.mealmate.model;


import java.sql.Timestamp;

public class User {

    private int userId;

    private String fullName;

    private String username;

    private String email;

    private String phoneNumber;

    private String passwordHash;

    private String role;

    private String address;

    private boolean isActive;

    private Timestamp createdAt;

    private Timestamp updatedAt;

    
	public User() {
		super();
	}


	public User(int userId, String fullName, String username, String email, String phoneNumber, String passwordHash,
			String role, String address, boolean isActive, Timestamp createdAt, Timestamp updatedAt) {
		super();
		this.userId = userId;
		this.fullName = fullName;
		this.username = username;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.passwordHash = passwordHash;
		this.role = role;
		this.address = address;
		this.isActive = isActive;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}


	public int getUserId() {
		return userId;
	}


	public void setUserId(int userId) {
		this.userId = userId;
	}


	public String getFullName() {
		return fullName;
	}


	public void setFullName(String fullName) {
		this.fullName = fullName;
	}


	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}


	public String getPasswordHash() {
		return passwordHash;
	}


	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}


	public String getRole() {
		return role;
	}


	public void setRole(String role) {
		this.role = role;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public boolean isActive() {
		return isActive;
	}


	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}


	public Timestamp getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}


	public Timestamp getUpdatedAt() {
		return updatedAt;
	}


	public void setUpdatedAt(Timestamp updatedAt) {
		this.updatedAt = updatedAt;
	}


	@Override
	public String toString() {
		return "User [userId=" + userId + ", fullName=" + fullName + ", username=" + username + ", email=" + email
				+ ", phoneNumber=" + phoneNumber + ", passwordHash=" + passwordHash + ", role=" + role + ", address="
				+ address + ", isActive=" + isActive + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + "]";
	}

	
    
}
