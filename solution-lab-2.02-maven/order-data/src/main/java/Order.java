import com.google.gson.Gson;

import java.util.List;

public class Order {
    static void main() {
        CustomerItems customerItems1 = new CustomerItems(200 , "Clothes" , 20.00);
        CustomerItems customerItems2 = new CustomerItems(100 , "Food" , 12.50);
        CustomerItems customerItems3 = new CustomerItems(300 , "Car materials" , 34.00);

        OrderProcessor orderProcessor = new OrderProcessor(1000, 20000 , List.of(customerItems1, customerItems2, customerItems3));

        Gson gson = new Gson();

        String json = gson.toJson(orderProcessor);

        System.out.println("Java objects mapping to json");

        System.out.println(json);

        System.out.println("Here we will do opposite process");
        System.out.println("JSON ---> JAVA ");

        OrderProcessor orderProcessorFromJson = gson.fromJson(json , OrderProcessor.class);

        System.out.println(orderProcessorFromJson.getOrderId());
        System.out.println(orderProcessorFromJson.getItems());
        System.out.println(orderProcessorFromJson.getTotal());

    }
}
