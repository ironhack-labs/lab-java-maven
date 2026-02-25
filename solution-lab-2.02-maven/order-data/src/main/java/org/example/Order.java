package org.example;

import java.util.List;

public class Order {
   private String orderId;
   private String customer;
   private List<OrderItem> items;
   private double total;

    public Order(String orderId, String customer, List<OrderItem> items,double total) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.total = total;
    }

    public String getOrderId() {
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

    public void setOrderId(String orderId) {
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
}
