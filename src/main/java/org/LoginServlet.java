package org.example;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (("admin".equals(username) && "1234".equals(password)) ||
            ("milly".equals(username) && "1111".equals(password)) ||
            ("jane".equals(username) && "3333".equals(password)) ||
            ("Ismail".equals(username) && "2222".equals(password))) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("SessionLifetime");

        } else {

            response.setContentType("text/html");
            response.getWriter().println(
                "<h2>Invalid Username or Password</h2>");
        }
    }
}