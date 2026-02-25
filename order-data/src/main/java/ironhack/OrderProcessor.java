package ironhack;

import com.google.gson.Gson;

public class OrderProcessor {
    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();
        processor.processOrder();
    }

    Gson gson = new Gson();


   String jsonOrder= """
           {
                "orderId": "12345",
                "customerId": "67890",
                "items": [
                     {"productId": "111", "name": "Laptop", "quantity": 2, "price": 10.0},
                     {"productId": "222", "name": "Camera", "quantity": 1, "price": 20.0}
                ]
              }
           """;



    Order order = gson.fromJson(jsonOrder, Order.class);

    public void processOrder () {
        System.out.println("Processing order: " + order.getOrderId());
        System.out.println("Customer ID: " + order.getCustomerId());
        System.out.println("Items:");
        for (Item item : order.getItems()) {
            System.out.println("- " + item.getName() + ": " + item.getQuantity() + " x $" + item.getPrice());
        }

    }


}
