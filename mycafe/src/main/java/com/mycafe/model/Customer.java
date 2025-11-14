package com.mycafe.model;

import java.io.Serializable;
import java.util.Objects;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    private String fullName;
    private int age;
    private String shippingAddress;
    private boolean goldMember;

    public Customer(String fullName, int age, String shippingAddress, boolean goldMember) {
        this.fullName = fullName;
        this.age = age;
        this.shippingAddress = shippingAddress;
        this.goldMember = goldMember;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public boolean isGoldMember() {
        return goldMember;
    }

    public void setGoldMember(boolean goldMember) {
        this.goldMember = goldMember;
    }

    public boolean isSeniorCitizen() {
        return age >= 55;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Customer)) {
            return false;
        }
        Customer customer = (Customer) o;
        return age == customer.age
                && goldMember == customer.goldMember
                && Objects.equals(fullName, customer.fullName)
                && Objects.equals(shippingAddress, customer.shippingAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, age, shippingAddress, goldMember);
    }
}

