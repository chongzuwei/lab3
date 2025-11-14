package com.mycafe.controller;

import com.mycafe.model.Customer;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "CustomerDetailServlet", urlPatterns = "/customer-detail")
public class CustomerDetailServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String fullname = trimToNull(request.getParameter("fullname"));
        String ageParam = trimToNull(request.getParameter("age"));
        String address = trimToNull(request.getParameter("address"));
        String membership = trimToNull(request.getParameter("membership"));

        List<String> errors = new ArrayList<>();

        if (fullname == null || fullname.length() < 10 || fullname.length() > 30) {
            errors.add("Full name is mandatory and must be between 10 and 30 characters.");
        }

        int age = 0;
        if (ageParam == null) {
            errors.add("Age is mandatory.");
        } else {
            try {
                age = Integer.parseInt(ageParam);
                if (age < 1 || age > 100) {
                    errors.add("Age must be between 1 and 100.");
                }
            } catch (NumberFormatException ex) {
                errors.add("Age must be a valid integer.");
            }
        }

        if (address == null || address.length() < 20 || address.length() > 100) {
            errors.add("Shipping address is mandatory and must be between 20 and 100 characters.");
        }

        if (membership == null || !(membership.equalsIgnoreCase("yes") || membership.equalsIgnoreCase("no"))) {
            errors.add("Please select a valid membership option.");
        }

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("fullname", fullname != null ? fullname : "");
            request.setAttribute("age", ageParam != null ? ageParam : "");
            request.setAttribute("address", address != null ? address : "");
            request.setAttribute("membership", membership != null ? membership : "");
            request.getRequestDispatcher("CustomerDetail.jsp").forward(request, response);
            return;
        }

        boolean goldMember = "yes".equalsIgnoreCase(membership);
        Customer customer = new Customer(fullname, age, address, goldMember);

        HttpSession session = request.getSession(true);
        session.setAttribute("customer", customer);
        session.removeAttribute("orderSummary");
        session.removeAttribute("paymentMethod");

        response.sendRedirect(request.getContextPath() + "/CustomerOrder.jsp");
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}

