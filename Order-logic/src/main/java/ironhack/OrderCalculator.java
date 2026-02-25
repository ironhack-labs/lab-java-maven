package ironhack;


import java.util.ArrayList;
import java.util.List;

public class OrderCalculator {




    public static double calculateTotalPrice(Order order) {
        double total = 0;
        for (Item item : order.getItems()) {
            total += item.getQuantity() * item.getPrice();

        }
        return total;
    }

    public static List<Item> filterItemsByPrice(Order order, double price){
        List<Item> filteredItems = new ArrayList<>();
        for (Item item : order.getItems()) {
            if(item.getPrice()==price){
                filteredItems.add(item);
            }
        }
        return filteredItems;
    }

    public static void main(String[] args) {
      OrderProcessor orderProcessor = new OrderProcessor();


        System.out.println("Total price: " + calculateTotalPrice(orderProcessor.order));
        System.out.println("Items with price 10.0: " + filterItemsByPrice(orderProcessor.order, 10.0));
    }








    }







