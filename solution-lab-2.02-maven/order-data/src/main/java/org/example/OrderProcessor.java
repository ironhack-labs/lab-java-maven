package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class OrderProcessor {
    public static void main(String[] args) {
        String orderJson = """
            {
              "orderId": "123",
              "customer": "Elcin",
              "items": [
                {"productId": "p1", "quantity": 2, "price": 10.5},
                {"productId": "p2", "quantity": 1, "price": 5.0}
              ],
              "total": 26.0
            }
            """;
        Gson gson = new Gson();
        Order order = gson.fromJson(orderJson, Order.class);
        System.out.println(order);

        System.out.println("=== ORDER-DATA TEST ===");
        System.out.println("OrderId: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomer());

        for (OrderItem item : order.getItems()) {
            System.out.println(
                            "price=" + item.getPrice() +
                            ", qty=" + item.getQuantity()
            );
        }

        System.out.println("Total: " + order.getTotal());
    }


}
