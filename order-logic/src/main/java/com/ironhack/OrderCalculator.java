package com.ironhack;

import com.ironhack.data.Order;
import com.ironhack.data.OrderItem;
import com.ironhack.data.OrderProcessor;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class OrderCalculator {
    public static void main(String[] args) {
        System.out.println("----Calculating business logic----");
        Order myOrder = OrderProcessor.getParsedOrder();
        OrderCalculator calculator = new OrderCalculator();
        calculator.calculateTotalAndPrint(myOrder);

    }

    public void calculateTotalAndPrint(Order order) {
        double calculatedTotal = 0;
        for (OrderItem item : order.getItems()) {
            calculatedTotal += item.getPrice();
        }
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Total: " + calculatedTotal + "$");

        System.out.println("Expensive items: ");
        for (OrderItem item : order.getItems()) {
            if (item.getPrice() > 20) {
                System.out.println("-" + item.getName() + " (" + item.getPrice() + ")");
            }
        }
    }
}
