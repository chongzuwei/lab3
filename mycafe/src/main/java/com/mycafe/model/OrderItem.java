package com.mycafe.model;

import java.io.Serializable;
import java.util.Objects;

public class OrderItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String setName;
    private final String drink;
    private final int quantity;
    private final double unitPrice;

    public OrderItem(String setName, String drink, int quantity, double unitPrice) {
        this.setName = setName;
        this.drink = drink;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getSetName() {
        return setName;
    }

    public String getDrink() {
        return drink;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getLineTotal() {
        return unitPrice * quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OrderItem)) {
            return false;
        }
        OrderItem orderItem = (OrderItem) o;
        return quantity == orderItem.quantity
                && Double.compare(orderItem.unitPrice, unitPrice) == 0
                && Objects.equals(setName, orderItem.setName)
                && Objects.equals(drink, orderItem.drink);
    }

    @Override
    public int hashCode() {
        return Objects.hash(setName, drink, quantity, unitPrice);
    }
}

