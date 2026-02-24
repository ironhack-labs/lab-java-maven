package com.ironhack.model;

import java.util.List;

public class Order {
    private int orderId;
    private String customer;
    private List<OrderItem> items;
    private double total;

    public Order(int orderId, String customer, List<OrderItem> Items, double total) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = Items;
        this.total = total;
    }
    public Order() {}

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }
}
