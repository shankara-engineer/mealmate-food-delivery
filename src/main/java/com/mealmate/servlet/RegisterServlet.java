package com.mealmate.servlet;

import java.io.IOException;

import com.mealmate.daoimpl.UserDAOImpl;
import com.mealmate.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost( HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String fullName =request.getParameter("fullName");
                

        String username = request.getParameter("username");
               

        String email =  request.getParameter("email");
              

        String phoneNumber =request.getParameter("phoneNumber");
                

        String address =request.getParameter("address");
                

        String password = request.getParameter("password");
               

        User user = new User();

        user.setFullName(fullName);
        user.setUsername(username);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setAddress(address);

        user.setPasswordHash(password);

        user.setRole("CUSTOMER");

        UserDAOImpl userDAOImpl =
                new UserDAOImpl();

        int result =
                userDAOImpl.addUser(user);

        if(result > 0) {
        	response.sendRedirect("login.jsp");
        }
        else {

            response.getWriter().println(
                    "Registration Failed");

        }

    }

}