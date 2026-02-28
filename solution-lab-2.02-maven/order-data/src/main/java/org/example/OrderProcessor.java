package org.example;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.List;

public class OrderProcessor {
    public static void main(String[] args) throws IOException {
        String ordersJson = """
[
  {
    "orderId": 1,
    "customer": "Ulvi",
    "items": [
      {"name": "phone", "quantity": 2, "price": 203.7},
      {"name": "jeans", "quantity": 4, "price": 28.3}
    ]
  },
  {
    "orderId": 2,
    "customer": "Esnad",
    "items": [
      {"name": "phone", "quantity": 1, "price": 203.7},
      {"name": "jeans", "quantity": 2, "price": 28.3},
      {"name": "hat", "quantity": 2, "price": 13.7}
    ]
  },
  {
    "orderId": 3,
    "customer": "Aysel",
    "items": [
      {"name": "laptop", "quantity": 1, "price": 899.99},
      {"name": "mouse", "quantity": 1, "price": 19.99}
    ]
  }
]
""";
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Order[] ordersArray = gson.fromJson(ordersJson, Order[].class);
        List<Order> orders = Arrays.asList(ordersArray);
        orders.forEach(System.out::println);
    }
}
