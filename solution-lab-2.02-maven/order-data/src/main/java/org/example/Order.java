package org.example;

import com.google.gson.annotations.SerializedName;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {
    @SerializedName("order_id")
    private UUID id;
    private Customer customer;
    private List<OrderItem> items=new ArrayList<>();
    private BigDecimal total;

    public Order(UUID id, Customer customer, List<OrderItem> items, BigDecimal total) {
        this.id = id;
        this.customer = customer;
        this.items = items;
        this.total = total;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "{" +
                "\norder_id: " + id +
                ",\ncustomer: "+customer.toString() +
                ",\nitems: " + items.toString() +
                ",\ntotal :" + total +
                "\n}";
    }
}
