package com.ironhack.processor;

import com.google.gson.Gson;
import com.ironhack.model.Order;

public class OrderProcessor {
    public static void main(String[] args){
        String json = "{"
                + "\"orderId\": 101,"
                + "\"customer\": \"John Doe\","
                + "\"total\": 150.50,"
                + "\"items\": ["
                + "  {\"itemName\": \"Laptop Bag\", \"quantity\": 1, \"price\": 50.50},"
                + "  {\"itemName\": \"Mechanical Keyboard\", \"quantity\": 1, \"price\": 100.00}"
                + "]"
                + "}";

        Gson gson = new Gson();
        Order order = gson.fromJson(json, Order.class);

        System.out.println("Order ID: " + order.getOrderId()
        + " Customer Name: " + order.getCustomer()
        + " Total Price: " + order.getTotal()
        + " Item Count: " + order.getItems().size());
    }
}
