package com.mealmate.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

import com.mealmate.dao.OrderDAO;
import com.mealmate.model.Order;
import com.mealmate.model.OrderItem;
import com.mealmate.util.DBConnection;

public class OrderDAOImpl
implements OrderDAO {

    private Connection connection;

    public OrderDAOImpl() {

        connection = DBConnection.getConnection();

               
    }

    @Override
    public int addOrder(Order order) {

        int orderId = 0;

        String INSERT_QUERY ="INSERT INTO orders(user_id,restaurant_id,total_amount,order_status,payment_method,delivery_address)"
        		+ " VALUES(?,?,?,?,?,?)";
               
        try {

            PreparedStatement preparedStatement = connection.prepareStatement(INSERT_QUERY,Statement.RETURN_GENERATED_KEYS);
                  
            preparedStatement.setInt(1, order.getUserId());
              
            preparedStatement.setInt(2, order.getRestaurantId());
         
            preparedStatement.setDouble(3,order.getTotalAmount());
          
            preparedStatement.setString(4,order.getOrderStatus());
      
            preparedStatement.setString(5, order.getPaymentMethod());
                     
            preparedStatement.setString( 6,  order.getDeliveryAddress());
                  
            preparedStatement.executeUpdate();

            ResultSet resultSet = preparedStatement .getGeneratedKeys();
                   
            if(resultSet.next()) {

                orderId = resultSet.getInt(1);
                       
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return orderId;
    }

    @Override
    public void addOrderItems(int orderId, List<OrderItem> orderItems) {
            
              String INSERT_QUERY ="INSERT INTO order_items(order_id,menu_item_id,quantity,item_price,subtotal) "
              		+ "VALUES(?,?,?,?,?)";
                                
              

        try {

            PreparedStatement preparedStatement =connection.prepareStatement(INSERT_QUERY);
                    
                            

            for(OrderItem item : orderItems) {

                preparedStatement.setInt(1,orderId);
                    
                 preparedStatement.setInt(2,item.getMenuItemId());
                        
                preparedStatement.setInt(3,item.getQuantity());
                  
                preparedStatement.setDouble( 4,item.getItemPrice());
             
                preparedStatement.setDouble(5,item.getSubtotal());
              
                preparedStatement.addBatch();
            }

            preparedStatement.executeBatch();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}