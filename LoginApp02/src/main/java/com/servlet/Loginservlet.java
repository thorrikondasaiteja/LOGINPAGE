package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.vcube.DBconnection.DBconnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login123")
public class Loginservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Loginservlet() {}

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        String username = request.getParameter("uname").trim();
        String password = request.getParameter("pass").trim();
        
        try {
            boolean status = DBconnection.validateUser(username, password);

            out.println("<html>");
            out.println("<body style='background-color:" + (status ? "red" : "green") + ";'>");

            if (status) {
                out.println("<h1>Welcome, " + username + "!</h1>");
            } else {
                out.println("<h1>Invalid credentials</h1>");
            }

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<html><body><h2>Error occurred: " + e.getMessage() + "</h2></body></html>");
        }
    }
}
