import java.util.List;

public class OrderCalculator {
    public static void main(String[] args) {
        CustomerItems item1 = new CustomerItems(2, "Laptop", 1200.0);
        CustomerItems item2 = new CustomerItems(5, "Mouse", 25.0);

        List<CustomerItems> items = List.of(item1, item2);

        OrderCalculator calculator = new OrderCalculator();
        double result = calculator.total(items);

        System.out.println("Total order value calculated: " + result);
    }

    public double total(List<CustomerItems> items) {
        double sum = 0;
        for (CustomerItems item : items) {
            sum += item.getAmount() * item.getPrice();
        }
        return sum;
    }
}