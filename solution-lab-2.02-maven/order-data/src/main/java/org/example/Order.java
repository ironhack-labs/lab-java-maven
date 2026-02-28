package org.example;

import java.util.List;

public class Order {
    private int orderId;
    private String customer;
    private List<OrderItem> items;
    private double total;

    public Order(int orderId, String customer, List<OrderItem> items) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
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
        double sum=0;
        for(OrderItem orderItem:items){
            sum+=orderItem.getPrice()*orderItem.getQuantity();
        }
        return sum;
    }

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
    @Override
    public String toString() {
        return "Order Id: " + orderId +
                "\nCustomer: " + customer +
                "\nItems: " + items +
                "\nTotal: " + getTotal() + "\n";
    }

}
