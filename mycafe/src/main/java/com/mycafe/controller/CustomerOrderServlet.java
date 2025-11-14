package com.mycafe.controller;

import com.mycafe.model.Customer;
import com.mycafe.model.OrderItem;
import com.mycafe.model.OrderSummary;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name = "CustomerOrderServlet", urlPatterns = "/customer-order")
public class CustomerOrderServlet extends HttpServlet {

    private static final Map<String, Double> SET1_PRICING = createSet1Pricing();
    private static final Map<String, Double> SET2_PRICING = createSet2Pricing();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("customer") == null) {
            response.sendRedirect(request.getContextPath() + "/CustomerDetail.jsp");
            return;
        }

        Customer customer = (Customer) session.getAttribute("customer");

        String drink1 = trimToNull(request.getParameter("drink1"));
        String drink2 = trimToNull(request.getParameter("drink2"));
        boolean hashbrownSelected = request.getParameter("hashbrownChkbox") != null;
        boolean hotcakesSelected = request.getParameter("hotcakesChkbox") != null;
        String set1QuantityParam = trimToNull(request.getParameter("set1Quantity"));
        String set2QuantityParam = trimToNull(request.getParameter("set2Quantity"));

        List<String> errors = new ArrayList<>();

        int set1Quantity = parseQuantity(set1QuantityParam, "Set 1 quantity", errors);
        int set2Quantity = parseQuantity(set2QuantityParam, "Set 2 quantity", errors);

        if (hashbrownSelected && drink1 == null) {
            errors.add("Please choose a drink for Set 1.");
        }
        if (hotcakesSelected && drink2 == null) {
            errors.add("Please choose a drink for Set 2.");
        }

     

        OrderSummary summary = new OrderSummary();

        if (hashbrownSelected && set1Quantity > 0) {
            double unitPrice = resolveUnitPrice(SET1_PRICING, drink1, errors, "Set 1");
            if (unitPrice > 0) {
                summary.addItem(new OrderItem("Set 1: Hashbrown with drink", drink1, set1Quantity, unitPrice));
            }
        }

        if (hotcakesSelected && set2Quantity > 0) {
            double unitPrice = resolveUnitPrice(SET2_PRICING, drink2, errors, "Set 2");
            if (unitPrice > 0) {
                summary.addItem(new OrderItem("Set 2: Hot Pancakes with drink", drink2, set2Quantity, unitPrice));
            }
        }

        if (!summary.hasItems()) {
            errors.add("Unable to create order items. Please review your selections.");
        }

       

        double subtotal = summary.getSubtotal();
        double seniorDiscount = customer.isSeniorCitizen() ? subtotal * 0.05 : 0;
        double membershipDiscount = customer.isGoldMember() ? subtotal * 0.10 : 0;
        summary.setSeniorDiscountAmount(roundCurrency(seniorDiscount));
        summary.setMembershipDiscountAmount(roundCurrency(membershipDiscount));

        session.setAttribute("orderSummary", summary);
        response.sendRedirect(request.getContextPath() + "/CustomerPayment.jsp");
    }

    private static Map<String, Double> createSet1Pricing() {
        Map<String, Double> map = new HashMap<>();
        map.put("coffee", 10.00);
        map.put("milo", 13.00);
        return map;
    }

    private static Map<String, Double> createSet2Pricing() {
        Map<String, Double> map = new HashMap<>();
        map.put("coffee", 11.00);
        map.put("milo", 15.00);
        map.put("lemon tea", 12.00);
        return map;
    }

    private int parseQuantity(String quantityParam, String label, List<String> errors) {
        if (quantityParam == null) {
            errors.add(label + " is required.");
            return 0;
        }

        try {
            int quantity = Integer.parseInt(quantityParam);
            if (quantity < 0 || quantity > 20) {
                errors.add(label + " must be between 0 and 20.");
            }
            return quantity;
        } catch (NumberFormatException ex) {
            errors.add(label + " must be a valid integer.");
            return 0;
        }
    }

    private double resolveUnitPrice(Map<String, Double> priceMap, String drink, List<String> errors, String setName) {
        if (drink == null) {
            errors.add("Missing drink selection for " + setName + ".");
            return 0;
        }
        Double price = priceMap.get(drink.toLowerCase());
        if (price == null) {
            errors.add("Invalid drink selection for " + setName + ".");
            return 0;
        }
        return price;
    }



    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private double roundCurrency(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}

