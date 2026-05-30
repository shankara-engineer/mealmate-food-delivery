package com.mealmate.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.mealmate.daoimpl.OrderDAOImpl;
import com.mealmate.model.Cart;
import com.mealmate.model.CartItem;
import com.mealmate.model.Order;
import com.mealmate.model.OrderItem;
import com.mealmate.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(  HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
          
        HttpSession session =request.getSession();
               
        Cart cart =(Cart) session.getAttribute("cart");
              
        User user =(User) session.getAttribute("loggedInUser");
        if(user==null) {
        	response.sendRedirect("login.jsp");
        	return;
        }
                               
        if(cart == null || cart.isEmpty()) {

            response.sendRedirect("cart.jsp");

            return;
        }
  
        
        //  Create Order Object
         

        Order order =new Order();
                

        order.setUserId(user.getUserId());
                

        order.setRestaurantId(cart.getRestaurantId());
                

        order.setTotalAmount(cart.getTotalPrice());
                

        order.setOrderStatus("PENDING");
                

        order.setPaymentMethod( "COD");
               

        order.setDeliveryAddress(user.getAddress());
                

        
        // Insert Order
         

        OrderDAOImpl orderDAOImpl =new OrderDAOImpl();
                

        int orderId = orderDAOImpl.addOrder(order);
               

        
        // Convert CartItems To OrderItems
         

        List<OrderItem> orderItems =  new ArrayList<OrderItem>();
             
        Collection<CartItem> cartItems =cart.getItems();
        
        for(CartItem cartItem : cartItems) {

            OrderItem orderItem = new OrderItem();
                   
            orderItem.setOrderId(orderId);

            orderItem.setMenuItemId( cartItem.getMenuItemId());
                  

            orderItem.setQuantity(
                    cartItem.getQuantity());

            orderItem.setItemPrice(
                    cartItem.getPrice());

            orderItems.add(orderItem);

        }

        
         // Insert Order Items
         
         

        orderDAOImpl.addOrderItems(orderId, orderItems);
                
        
         // Clear Cart
         

        cart.clearCart();

        session.setAttribute( "cart",cart);

                   
        
         // Redirect Success Page
         

        response.sendRedirect( "success.jsp");
               

    }

}