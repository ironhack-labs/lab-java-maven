package com.ironhack;

public class OrderItem {
    private String name;
    private double price;

    // Getter və toString (Məlumatı görmək üçün)
    @Override
    public String toString() {
        return name + " (" + price + "$)";
    }
}
