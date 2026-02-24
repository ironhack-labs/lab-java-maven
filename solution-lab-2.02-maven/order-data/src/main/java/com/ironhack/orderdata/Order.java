package com.ironhack.orderdata;

import java.util.List;

/**
 * Represents an Order entity mapped from JSON data.
 */
public class Order {
    private String orderId;
    private String customer;
    private List<OrderItem> items;
    private double total;

    // Default constructor for Gson
    public Order() {
    }

    public Order(String orderId, String customer, List<OrderItem> items, double total) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.total = total;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", customer='" + customer + '\'' +
                ", items=" + items +
                ", total=" + total +
                '}';
    }
}