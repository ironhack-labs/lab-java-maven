package ironhack;

import ironhack.Orders.Order;
import ironhack.Orders.OrderItems;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static ironhack.OrderProcessor.readAndReturn;

public class OrderCalculator {
    static void main() {
        Order order = readAndReturn();
        System.out.println(totalCalculator(order));

        List<OrderItems> filteredOrders = filterByPrice(order, new BigDecimal("25.50"));

        for(OrderItems item: filteredOrders) {
            System.out.println(item);
        }

        System.out.println(getMostExpensiveItem(order));
    }
    public static BigDecimal totalCalculator(Order orders) {
        BigDecimal totalValue = new BigDecimal("0");
        for(OrderItems item: orders.getItems()) {
            totalValue = totalValue.add(item.getPrice());
        }
        return totalValue;
    }

    public static List<OrderItems> filterByPrice(Order orders, BigDecimal price) {
        List<OrderItems> items = new ArrayList<>();
        for(OrderItems item: orders.getItems()) {
            if (item.getPrice().equals(price)) {
                items.add(item);
            }
        }
        return items;
    }

    public static OrderItems getMostExpensiveItem(Order orders) {
        OrderItems mostExpensiveItem = null;
        for(OrderItems item: orders.getItems()) {
            if (mostExpensiveItem == null || item.getPrice().compareTo(mostExpensiveItem.getPrice()) > 0) {
                mostExpensiveItem = item;
            }
        }
        return mostExpensiveItem;
    }
}
