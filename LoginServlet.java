package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set response content type
        response.setContentType("text/html;charset=UTF-8");
        
        // Get parameters from form
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        PrintWriter out = response.getWriter();
        
        // Check password length
        if (password.length() < 8) {
            out.println("<html>");
            out.println("<head><title>Login Result</title></head>");
            out.println("<body style='font-family: Arial; margin: 50px;'>");
            out.println("<h2>Hello " + username + ", your password is weak. Try a strong one.</h2>");
            out.println("<a href='index.html'>Back to Login</a>");
            out.println("</body>");
            out.println("</html>");
        } else {
            out.println("<html>");
            out.println("<head><title>Login Result</title></head>");
            out.println("<body style='font-family: Arial; margin: 50px;'>");
            out.println("<h2>Welcome " + username + "</h2>");
            out.println("<a href='index.html'>Back to Login</a>");
            out.println("</body>");
            out.println("</html>");
        }
        
        out.close();
    }
}
