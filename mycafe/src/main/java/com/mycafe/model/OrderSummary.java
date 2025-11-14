package com.mycafe.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderSummary implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<OrderItem> items = new ArrayList<>();
    private double subtotal;
    private double seniorDiscountAmount;
    private double membershipDiscountAmount;

    public void addItem(OrderItem item) {
        if (item != null && item.getQuantity() > 0) {
            items.add(item);
            subtotal += item.getLineTotal();
        }
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getSeniorDiscountAmount() {
        return seniorDiscountAmount;
    }

    public void setSeniorDiscountAmount(double seniorDiscountAmount) {
        this.seniorDiscountAmount = seniorDiscountAmount;
    }

    public double getMembershipDiscountAmount() {
        return membershipDiscountAmount;
    }

    private double roundCurrency(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public void setMembershipDiscountAmount(double membershipDiscountAmount) {
        this.membershipDiscountAmount = membershipDiscountAmount;
    }

    public double getTotalDiscount() {
        return roundCurrency(seniorDiscountAmount + membershipDiscountAmount);
    }

    public double getGrandTotal() {
        return roundCurrency(Math.max(0, subtotal - getTotalDiscount()));
    }

    public boolean hasItems() {
        return !items.isEmpty();
    }
}

