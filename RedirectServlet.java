package com.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RedirectServlet")
public class RedirectServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get the search query from input
        String query = request.getParameter("searchQuery");
        
        // If query is provided, redirect to Google search with the query
        if (query != null && !query.trim().isEmpty()) {
            String googleSearchUrl = "https://www.google.com/search?q=" + 
                java.net.URLEncoder.encode(query, "UTF-8");
            response.sendRedirect(googleSearchUrl);
        } else {
            // If no query provided, just redirect to Google
            response.sendRedirect("https://www.google.com");
        }
    }
}
