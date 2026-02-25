package org.example;

import java.util.ArrayList;
import java.util.List;

import static org.example.OrderCalculator.totalPrice;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<OrderItem> items1 = List.of(new OrderItem("p1", 2, 10), new OrderItem("p2", 3, 15));
        Order order1 = new Order("1", "Alice", items1, 200);
        List<OrderItem> items2 = List.of(new OrderItem("p1", 2, 10), new OrderItem("p2", 3, 15));
        Order order2 = new Order("1", "Alice", items1, 22);
        List<Order> orders = List.of(order1, order2);
        List<Order> filtered = OrderCalculator.filterOrdersTotal(orders);

        System.out.println("Total > 50 olanlar:");
        for (Order order : filtered) {
            System.out.println(order.getCustomer() + " -> " + order.getTotal());
        }

        totalPrice(order1);
    }
}