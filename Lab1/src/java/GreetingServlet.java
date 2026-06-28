/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * NAME : AMERRUL RAFIQUE BIN MOHAMED SULAIMAN
 * NO MATRIKS : S74232
 */
@WebServlet("/GreetingServlet")
public class GreetingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        
        if (name == null || name.trim().isEmpty()) {
            name = "Guest";
        }

        request.setAttribute("user", name);
        
        request.getRequestDispatcher("greeting.jsp").forward(request, response);
    }
}
