package org.example;

import java.io.*;
import java.util.Date;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class SessionLifetimeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check whether the user is logged in
        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("LOGIN.html");
            return;
        }

        // Invalidate session if requested
        String action = request.getParameter("action");

        if ("invalidate".equals(action)) {

            session.invalidate();

            response.sendRedirect("LOGIN.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Session Lifetime</title>");
        out.println("</head>");

        out.println("<body>");

        out.println("<h2>SESSION LIFETIME USING COOKIES</h2>");

        out.println("<h3>Welcome, " + username + "!</h3>");

        out.println("<h3>Session Information</h3>");

        out.println("<p>Session Status: "
                + (session.isNew() ? "New Session" : "Existing Session")
                + "</p>");

        out.println("<p>Session ID: "
                + session.getId() + "</p>");

        out.println("<p>Creation Time: "
                + new Date(session.getCreationTime()) + "</p>");

        out.println("<p>Last Accessed Time: "
                + new Date(session.getLastAccessedTime()) + "</p>");

        out.println("<p>Maximum Inactive Interval: "
                + session.getMaxInactiveInterval()
                + " seconds</p>");

        out.println("<br>");

        // Invalidate session link
        out.println("<a href='SessionLifetime?action=invalidate'>");
        out.println("<button>Invalidate Session</button>");
        out.println("</a>");

        out.println("<br><br>");

        // Reload link
        out.println("<a href='SessionLifetime'>");
        out.println("<button>Reload</button>");
        out.println("</a>");

        out.println("<br><br>");

        // Logout button
        out.println("<a href='LogoutServlet'>");
        out.println("<button>Logout</button>");
        out.println("</a>");

        out.println("</body>");
        out.println("</html>");
    }
}