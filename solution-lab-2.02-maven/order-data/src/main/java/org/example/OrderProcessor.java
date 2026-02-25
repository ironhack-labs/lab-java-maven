package org.example;

import com.google.gson.Gson;

public class OrderProcessor {
    public static void main(String[] args){
        String json= """
               {
               "orderId": "1",
               "customer": "yaqut",
               "items" : [
               {"name":"book", "price":18.5}
               ],
               "total" : 18.5
               }
               """;

        Gson gson =new Gson();
        Order order = gson.fromJson(json,Order.class);
        System.out.println("Order id: "+ order.getOrderId());
        System.out.println("Order Customer name: "+ order.getCustomer());
        System.out.println("Total: "+ order.getTotal());
        System.out.println("Items: ");
        for(OrderItem item: order.getItems()){
            System.out.println("Item Name: "+ item.getName()+" Item Price: "+ item.getPrice());
        }
    }
}
