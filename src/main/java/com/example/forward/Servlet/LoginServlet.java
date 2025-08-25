package com.example.forward.Servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.http.HttpClient;

public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String uname = request.getParameter("uname");
        String pass = request.getParameter("upwd");
        RequestDispatcher requestDispatcher = null;
        if(uname.equals("om") && pass.equals("om")) {
       requestDispatcher = request.getRequestDispatcher("Success.html");
       requestDispatcher.forward(request,response);


        }else{
            requestDispatcher = request.getRequestDispatcher("Failure.html");

            requestDispatcher.forward(request,response);
        }


    }
}
