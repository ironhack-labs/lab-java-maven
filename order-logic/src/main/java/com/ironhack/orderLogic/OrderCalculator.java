package com.ironhack.orderLogic;

import com.ironhack.orderData.Order;
import com.ironhack.orderData.OrderItem;

import java.math.BigDecimal;
import java.util.List;

public class OrderCalculator {
    public static void main(String[] args) {
        OrderItem item1 = new OrderItem("Laptop", 23.52);
        OrderItem item2 = new OrderItem("Iphone", 73.21);
        Order order = new Order(
                "IUOJWK-743-FUIUF",
                "Mishustin Mikhail",
                List.of(
                        item1,
                        item2
                ),
                0.00
        );
        BigDecimal total = new BigDecimal("0.00");

        for(OrderItem item : order.getItems()){
            BigDecimal priceOfItem = BigDecimal.valueOf(item.getPrice());
            total = total.add(priceOfItem);
        }
        double totalToDouble = total.doubleValue();
        order.setTotal(totalToDouble);

        System.out.println("Order id: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomer());
        System.out.println("Total: $" + order.getTotal());

        System.out.println("\nItems more expensive than $50:");
        for(OrderItem item : order.getItems()){
            if (item.getPrice()>=50){
                System.out.println("========================");
                System.out.println("Item name: " + item.getName());
                System.out.println("Item price: $" + item.getPrice());
            }
        }
    }
}