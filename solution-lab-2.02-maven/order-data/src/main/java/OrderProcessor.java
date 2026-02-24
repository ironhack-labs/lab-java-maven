import java.util.List;

public class OrderProcessor {

    private int orderId;
    private double total;
    private List<CustomerItems> items ;

    public OrderProcessor(int orderId, double total, List<CustomerItems> items) {
        this.orderId = orderId;
        this.total = total;
        this.items = items;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getTotal() {
        return total;
    }

    public List<CustomerItems> getItems() {
        return items;
    }
}
