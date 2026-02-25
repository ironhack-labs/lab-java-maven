package org.example;

import org.example.Order;
import org.example.OrderItem;

import java.util.ArrayList;
import java.util.List;

public class OrderCalculator {

    public static void totalPrice(Order order){
        double total= 0;
        for (OrderItem item : order.getItems()) {
            total += item.getPrice() * item.getQuantity();
        }
        System.out.println("All price: " + total);
    }

    public static List<Order> filterOrdersTotal(List<Order> orders) {
        List<Order> filteredOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getTotal() > 50) {
                filteredOrders.add(order);
            }
        }
        return filteredOrders;
    }

}
