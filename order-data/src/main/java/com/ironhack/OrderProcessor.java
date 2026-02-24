package com.ironhack;

import com.google.gson.Gson;

public class OrderProcessor {

    public static void main(String[] args) {

        String json = """
                {
                  "orderId": "1001",
                  "customer": "Yusif",
                  "items": [
                    {"name": "Laptop", "quantity": 1, "price": 1200.0},
                    {"name": "Mouse", "quantity": 2, "price": 25.0}
                  ],
                  "total": 1250.0
                }
                """;

        Gson gson = new Gson();
        Order order = gson.fromJson(json, Order.class);

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomer());
        System.out.println("Total: " + order.getTotal());
    }
}
