package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class OrderCalculator {
    static void main() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Customer customer = new Customer("Mikayil", "miko@gmail.com");
        OrderItem item1 = new OrderItem(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"), "USB", 2, 5.50);
        OrderItem item2 = new OrderItem(UUID.fromString("125e4667-e89b-12d3-a456-426614174000"), "Printer", 1, 35.00);
        List<OrderItem> items = List.of(item1, item2);
        BigDecimal total = calculateTotal(items);
        Order order = new Order(UUID.fromString("e3e514f5-018f-4320-9b57-d602bd17a581"),customer, items, total);
        System.out.println(gson.toJson(order));
    }

    public static BigDecimal calculateTotal(List<OrderItem> items) {
        BigDecimal sum = BigDecimal.valueOf(0);
        for (OrderItem item : items) {
            sum=sum.add(BigDecimal.valueOf(item.getQuantity()*item.getPrice()));
        }
        return sum;
    }
}
