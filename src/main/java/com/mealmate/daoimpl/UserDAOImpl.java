package com.mealmate.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mealmate.dao.UserDAO;
import com.mealmate.model.User;
import com.mealmate.util.DBConnection;

public class UserDAOImpl implements UserDAO {

	private Connection connection;

	public UserDAOImpl() {

		connection = DBConnection.getConnection();

	}

	@Override
	public int addUser(User user) {

		String INSERT_QUERY =
				"INSERT INTO users(full_name, username, email, phone_number, password_hash, role, address) "
						+ "VALUES(?,?,?,?,?,?,?)";

		try {

			PreparedStatement preparedStatement = connection.prepareStatement(INSERT_QUERY);

			preparedStatement.setString(1, user.getFullName());

			preparedStatement.setString(2, user.getUsername());

			preparedStatement.setString(3, user.getEmail());

			preparedStatement.setString(4, user.getPhoneNumber());

			preparedStatement.setString(5, user.getPasswordHash());

			preparedStatement.setString(6, user.getRole());

			preparedStatement.setString(7, user.getAddress());

			return preparedStatement.executeUpdate();

		} catch (Exception e) {

			e.printStackTrace();

		}

		return 0;
	}

	@Override
	public User getUserById(int userId) {

		String SELECT_QUERY = "SELECT * FROM users WHERE user_id=?";


		User user = null;

		try {

			PreparedStatement preparedStatement =  connection.prepareStatement(SELECT_QUERY);

			preparedStatement.setInt(1, userId);

			ResultSet resultSet =   preparedStatement.executeQuery();

			if(resultSet.next()) {

				user = new User();

				user.setUserId(resultSet.getInt("user_id"));
				user.setFullName(resultSet.getString("full_name"));
				user.setUsername(resultSet.getString("username"));
				user.setEmail(resultSet.getString("email"));
				user.setPhoneNumber(resultSet.getString("phone_number"));
				user.setPasswordHash(resultSet.getString("password_hash"));
				user.setRole(resultSet.getString("role"));
				user.setAddress(resultSet.getString("address"));
				user.setActive(resultSet.getBoolean("is_active"));
				user.setCreatedAt(resultSet.getTimestamp("created_at"));
				user.setUpdatedAt(resultSet.getTimestamp("updated_at"));

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return user;
	}

	@Override
	public User getUserByEmail(String email) {

		String SELECT_QUERY =  "SELECT * FROM users WHERE email=?";

		User user = null;

		try {

			PreparedStatement preparedStatement = connection.prepareStatement(SELECT_QUERY);


			preparedStatement.setString(1, email);

			ResultSet resultSet =  preparedStatement.executeQuery();


			if(resultSet.next()) {

				user = new User();

				user.setUserId(resultSet.getInt("user_id"));
				user.setFullName(resultSet.getString("full_name"));
				user.setUsername(resultSet.getString("username"));
				user.setEmail(resultSet.getString("email"));

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return user;
	}

	@Override
	public List<User> getAllUsers() {

		String SELECT_QUERY = "SELECT * FROM users";


		List<User> users =new ArrayList<User>();


		try {

			PreparedStatement preparedStatement =connection.prepareStatement(SELECT_QUERY);

			ResultSet resultSet = preparedStatement.executeQuery();

			while(resultSet.next()) {

				User user = new User();

				user.setUserId(resultSet.getInt("user_id"));
				user.setFullName(resultSet.getString("full_name"));
				user.setEmail(resultSet.getString("email"));

				users.add(user);

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return users;
	}

	@Override
	public int updateUser(User user) {

		String UPDATE_QUERY = "UPDATE users SET full_name=?, phone_number=?, address=? WHERE user_id=?";


		try {

			PreparedStatement preparedStatement =  connection.prepareStatement(UPDATE_QUERY);

			preparedStatement.setString(1, user.getFullName());
			preparedStatement.setString(2, user.getPhoneNumber());
			preparedStatement.setString(3, user.getAddress());
			preparedStatement.setInt(4, user.getUserId());

			return preparedStatement.executeUpdate();

		} catch (Exception e) {

			e.printStackTrace();

		}

		return 0;
	}

	@Override
	public int deleteUser(int userId) {

		String DELETE_QUERY ="DELETE FROM users WHERE user_id=?";

		try {

			PreparedStatement preparedStatement =connection.prepareStatement(DELETE_QUERY);

			preparedStatement.setInt(1, userId);

			return preparedStatement.executeUpdate();

		} catch (Exception e) {

			e.printStackTrace();

		}

		return 0;
	}

	@Override
	public User validateUser(String email, String password) {

		String SELECT_QUERY ="SELECT * FROM users WHERE email=? AND password_hash=?";

		User user = null;

		try {

			PreparedStatement preparedStatement =   connection.prepareStatement(SELECT_QUERY);

			preparedStatement.setString(1, email);

			preparedStatement.setString(2, password);

			ResultSet resultSet =preparedStatement.executeQuery();

			if(resultSet.next()) {

				user = new User();

				user.setUserId(resultSet.getInt("user_id"));

				user.setFullName(resultSet.getString("full_name"));

				user.setEmail( resultSet.getString("email"));

				user.setRole( resultSet.getString("role"));
				user.setAddress(resultSet.getString("address"));     

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

		return user;
	}

}