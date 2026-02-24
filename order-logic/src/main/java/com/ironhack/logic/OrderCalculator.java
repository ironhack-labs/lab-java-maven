package com.ironhack.logic;
import com.ironhack.model.Order;
import com.ironhack.model.OrderItem;

import java.util.List;

public class OrderCalculator {
    public static void main(String[] args) {
        Order testOrder = new  Order();
        testOrder.setCustomer("Test Customer");
        OrderItem item1 = new  OrderItem();
        item1.setQuantity(3);
        OrderItem item2 = new  OrderItem();
        item2.setQuantity(5);
        testOrder.setItems(List.of(item1,item2));
        OrderCalculator calculator = new OrderCalculator();
        double totalQty = calculator.calculateTotalQuantity(testOrder);
        System.out.println("Total Quantity: " + totalQty);
        if(totalQty == 8){
            System.out.println("Success!");
        }
    }
    public double calculateTotalQuantity(Order order){
        int quantity = 0;
        for( OrderItem orderItem : order.getItems()){
            quantity += orderItem.getQuantity();
        }
        return quantity;
    }
}
