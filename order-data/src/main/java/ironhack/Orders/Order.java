package ironhack.Orders;

import java.util.List;

public class Order {
    private String orderId;
    private String customer;
    private List<OrderItems> items;

    public Order(String orderId, List<OrderItems> items, String customer) {
        validateOrder(orderId, items, customer);
        this.orderId = orderId;
        this.items = items;
        this.customer = customer;
    }

    private void validateOrder(String orderId, List<OrderItems> items, String customer) {
        if (orderId == null) {
            throw new IllegalArgumentException("Name can't be null!");
        }

        if (items == null) {
            throw new IllegalArgumentException("Items can't be null!");
        }

        if (customer == null) {
            throw new IllegalArgumentException("Customer can't be null!");
        }
    }

    public String getOrderId() {
        return orderId;
    }

    public List<OrderItems> getItems() {
        return items;
    }

    public String getCustomer() {
        return customer;
    }

    @Override
    public String toString() {
        String orderList = "";
        for(OrderItems item: items) {
            orderList += item.toString();
        }
        return "{" +
                "orderId='" + orderId + '\'' +
                ", customer='" + customer + '\'' +
                ", items=" + orderList +
                '}';
    }
}
