package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class OrderProcessor {

    public static void main(String[] args) {
        String json = """
                {
                  "orderId": "ORD-2026-001",
                  "customerName": "Ilkin Ismayilov",
                  "items": [
                    {"productName": "Laptop", "quantity": 1, "unitPrice": 1499.99},
                    {"productName": "Mouse", "quantity": 2, "unitPrice": 24.50},
                    {"productName": "HDMI Cable", "quantity": 1, "unitPrice": 12.00}
                  ],
                  "total": 1560.99
                }
                """;

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        Order order = gson.fromJson(json, Order.class);

        System.out.println("Parsed Order:");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Items:");
        for (OrderItem item : order.getItems()) {
            System.out.printf("  - %s\n", item);
        }
        System.out.printf("Total (from JSON): %.2f%n", order.getTotal());

        double calculated = 0;
        for (OrderItem item : order.getItems()) {
            calculated += item.getSubtotal();
        }
        System.out.printf("Calculated total: %.2f%n", calculated);
    }
}
