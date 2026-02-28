package org.example;


import java.util.ArrayList;
import java.util.List;

public class OrderCalculator {
    public static void main(String[] args) {
        OrderItem orderItem1=new OrderItem("phone",2,203.7);
        OrderItem orderItem2=new OrderItem("jeans",4,28.3);
        OrderItem orderItem3=new OrderItem("hat",2,13.7);

        Order order1=new Order(1,"Ulvi",List.of(orderItem1,orderItem2));
        Order order2=new Order(2,"Esnad",List.of(orderItem1,orderItem2,orderItem3));

        List<Order> orders=List.of(order1,order2);
        System.out.println("TotalRevenue:"+totalRevenue(orders));

        System.out.println("Orders above 500");
        filteringHighValueOrders(orders,500);
    }

    public static double totalRevenue(List<Order> orders){
        double sum=0;
        for(Order order:orders){
            sum+=order.getTotal();
        }
        return sum;
    }
    public static void filteringHighValueOrders(List<Order> orders,double minValue ){
        for(Order order:orders){
            if(order.getTotal()>minValue){
                System.out.println("Id:"+order.getOrderId()
                        +"\nCustomer:"+order.getCustomer()
                        +"\nTotal:"+order.getTotal());
            }
        }
    }
}
