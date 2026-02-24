package org.example;

import com.google.gson.annotations.SerializedName;

import java.util.UUID;

public class OrderItem {
    @SerializedName("product_id")
    private UUID id;
    @SerializedName("product_name")
    private String name;
    private int quantity;
    private double price;

    public OrderItem(UUID id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "{" +
                "\nproduct_id: " + id +
                ",\nproduct_name: '" + name + '\'' +
                ",\nquantity: " + quantity +
                ",\nprice: " + price +
                '}';
    }
}
