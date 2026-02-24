package com.ironhack;

import java.util.List;

public class OrderCalculator {

    public static void main(String[] args) {

        OrderItem item1 = new OrderItem();
        OrderItem item2 = new OrderItem();

        List<Order> orders = List.of();

        double total = orders.stream()
                .mapToDouble(Order::getTotal)
                .sum();

        System.out.println("Grand Total: " + total);
    }
}
