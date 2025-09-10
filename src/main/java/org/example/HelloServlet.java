package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("this makes a change ...............");
    }




    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        String balanceParam = request.getParameter("balance");


        double balance = 0.0;

        try {

            if (balanceParam != null) {
                balance = Double.parseDouble(balanceParam);
            }
        } catch (NumberFormatException e) {
            response.getWriter().println("<p>Invalid input format!</p>");
            return;
        }

        SavingsAcc account = new SavingsAcc(balance);

        response.setContentType("text/html");
        response.getWriter().println("<h1>Account Info</h1>");
        response.getWriter().println("<p>Balance: " + account.getBalance() + "</p>");
    }





}
