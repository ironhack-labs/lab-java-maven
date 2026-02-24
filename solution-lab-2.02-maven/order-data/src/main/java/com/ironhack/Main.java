package com.ironhack;

public class Main {
    public static void main(String[] args) {
        String orderJson = """
                {
                  "orderId": "12312",
                  "customer": "Billy",
                  "orderItems": [
                    {
                      "name": "pencil",
                      "price": 2.99
                    },
                    {
                      "name": "laptop",
                      "price": 999.99
                    },
                    {
                      "name": "cap",
                      "price": 9.99
                    }
                  ],
                  "orderTotal": 1012.97
                }
                """;
        OrderProcessor orderProcessor = new OrderProcessor();
        Order myOrder = orderProcessor.processOrder(orderJson);

        System.out.println(myOrder.getOrderId());
        myOrder.printOrderItems();
        System.out.println(myOrder.getCustomer());
        System.out.println(myOrder.getOrderTotal());
    }
}