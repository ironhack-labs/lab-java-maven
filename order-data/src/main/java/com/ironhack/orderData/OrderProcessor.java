package com.ironhack.orderData;

import com.google.gson.Gson;

public class OrderProcessor {
    public static void main(String[] args) {
        String orderDetails = """
                {
                "order-id": "mssdmdai",
                "customer": "mikhail",
                "items": [
                    {"name": "gdffd", "price": 23.42}, 
                    {"name": "fgrhbreb", "price": 254.2}, 
                    {"name": "dsfdsfds", "price": 218.12}
                    ],
                "total": 495.74
                }
                """;
        Gson gson = new Gson();

        Order order = gson.fromJson(orderDetails, Order.class);
        System.out.println(order);
    }
}