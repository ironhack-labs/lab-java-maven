import com.ironhack.Order;

public class OrderCalculator {
    public static void main(String[] args) {
        Order o1 = new Order("Xelil",88.20);
        Order o2 = new Order("Celil",23);

        double sum = o1.getTotal()+ o2.getTotal();
        System.out.println("Customers are: " + o1.getCustomer() + " , " + o2.getCustomer());
        System.out.println("Total cost is: " + sum );

        if (sum > 100) {
            System.out.println("Since " + sum + " is higher than 100,this order is expensive");
        }
    }
}
