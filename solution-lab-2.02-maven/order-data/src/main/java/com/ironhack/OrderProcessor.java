package com.ironhack;

import com.google.gson.Gson;

public class OrderProcessor {
    public static void main(String[] args) {
        int orderId;
        String customer;
        String items;
        int total;


        String jsonText = "{'orderId': 3, 'customer': 'Mirmovsum', 'total': 99.9}";

        Gson gson = new Gson();

        Order myOrder = gson.fromJson(jsonText, Order.class);
        System.out.println(myOrder.toString());;
    }
}


