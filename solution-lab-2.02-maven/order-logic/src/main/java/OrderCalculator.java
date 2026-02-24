import java.util.List;


public class OrderCalculator {
    public static void main(String[] args) {

    }

    public double total(List<CustomerItems> items) {
        double sum = 0;
        for (CustomerItems item : items) {
            sum += item.getAmount() * item.getPrice();
        }
        return sum;
    }

}

