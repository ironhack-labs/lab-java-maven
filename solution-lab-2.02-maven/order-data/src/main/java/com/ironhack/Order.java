package com.ironhack;

import java.util.List;

public class Order {
    private int orderId;
    private String customer;
    private List<OrderItem> items;
    private double total;

    public Order() {}
    public Order(String customer, double total) {
        this.customer = customer;
        this.total = total;
    }

    //getters

    public int getOrderId() {
        return orderId;
    }

    public double getTotal() {
        return total;
    }

    public String getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    @Override  //bilmedim ne ucundu ? ve toString nedir :(
    public String toString() {
        return "Order ID: " + orderId + "\nCustomer: " + customer +
                "\nItems: " + items + "\nTotal: " + total;
    }
}

