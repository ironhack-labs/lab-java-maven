package ironhack;

import java.util.List;

public class Order {
    private String orderId;
    private String customerId;
    private List<Item> items;


    public Order(String orderId, String customerId, List<Item> items) {
        if (orderId == null) {
            throw new IllegalArgumentException("Order ID cannot be null");
        }

        if (customerId == null) {
            throw new IllegalArgumentException("Customer ID cannot be null");
        }

        if (items == null) {
            throw new IllegalArgumentException("Items cannot be null");
        }




        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;

    }

    public String getOrderId() {
        return orderId;
    }



    public String getCustomerId() {
        return customerId;
    }



    public List<Item> getItems() {
        return items;
    }




    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", items=" + items +
                '}';
    }
}
