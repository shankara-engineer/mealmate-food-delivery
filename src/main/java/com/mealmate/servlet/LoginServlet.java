package com.mealmate.servlet;

import java.io.IOException;

import com.mealmate.daoimpl.UserDAOImpl;
import com.mealmate.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            
        String email =request.getParameter("email");
                
        String password =request.getParameter("password");
                
        UserDAOImpl userDAOImpl =   new UserDAOImpl();
             
        User user = userDAOImpl.validateUser(email, password);

               
        if(user != null) {

            HttpSession session = request.getSession();
                 
            session.setAttribute("loggedInUser", user);

            response.sendRedirect("home");

        }
        else {

            response.getWriter().println( "Invalid Email Or Password");
                   

        }

    }

}