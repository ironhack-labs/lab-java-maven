package org.example;

import java.util.ArrayList;
import java.util.List;

public class OrderCalculator {
    public static void main(String[] args){
OrderItem item=new OrderItem("Book", 10.0);
OrderItem item1=new OrderItem("Puzzle",15.0);
List<OrderItem> items=new ArrayList<>();
items.add(item1);
items.add(item);

Order order=new Order("1","Yaqut",items,0);

double calculatedTotal=0;
for(OrderItem esya: order.getItems()){
    calculatedTotal+=esya.getPrice();
}
        System.out.println("Customer: "+order.getCustomer());
        System.out.println("Total : "+ calculatedTotal);
    }
}
