package com.mycafe.controller;

import com.mycafe.model.Customer;
import com.mycafe.model.OrderSummary;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "CustomerPaymentServlet", urlPatterns = "/customer-payment")
public class CustomerPaymentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/CustomerDetail.jsp");
            return;
        }

       

      

        String paymentMethod = trimToNull(request.getParameter("payment"));
        List<String> errors = new ArrayList<>();

        if (paymentMethod == null) {
            errors.add("Please select a payment method to proceed.");
        }

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("selectedPayment", paymentMethod);
            request.getRequestDispatcher("CustomerPayment.jsp").forward(request, response);
            return;
        }

        session.setAttribute("paymentMethod", paymentMethod);
        response.sendRedirect(request.getContextPath() + "/CustomerInvoice.jsp");
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}

