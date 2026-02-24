package com.ironhack.data;

import com.google.gson.Gson;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class OrderProcessor {
    public static Order getParsedOrder() {
        String json = "{\n" +
                "  \"orderId\": \"ORD-123\",\n" +
                "  \"customer\": \"Aysel Memmedova\",\n" +
                "  \"total\": 45.5,\n" +
                "  \"items\": [\n" +
                "    { \"name\": \"Laptop Case\", \"price\": 30.0 },\n" +
                "    { \"name\": \"Mouse\", \"price\": 15.5 }\n" +
                "  ]\n" +
                "}";
        Gson gson=new Gson();
        Order order=gson.fromJson(json,Order.class);
        System.out.println("Id of the order: "+order.getOrderId());
        System.out.println("Customer: "+order.getCustomer());
        for(OrderItem item : order.getItems()){
            System.out.println("Item's name: "+item.getName());
            System.out.println("Item's price: "+item.getPrice());
        }
        return order;
    }
    public static void main(String[] args){
        Order order = getParsedOrder();
        System.out.println("Data module verification: " + order.getOrderId());
    }
}
