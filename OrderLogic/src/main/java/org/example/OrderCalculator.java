package org.example;
import com.google.gson.Gson;

public class OrderCalculator {

    public static double calculateRealTotal(Order order) {
        double sum = 0;
        for (OrderItem item : order.getItems()) {
            sum += item.getSubtotal();
        }
        return sum;
    }

    public static boolean isTotalValid(Order order) {
        double calculated = calculateRealTotal(order);
        return Math.abs(calculated - order.getTotal()) < 0.01;
    }

    public static void main(String[] args) {
        String sampleJson = """
                {
                  "orderId": "ORD-2026-002",
                  "customerName": "Aysel Qasimova",
                  "items": [
                    {"productName": "Smartphone", "quantity": 1, "unitPrice": 899.00},
                    {"productName": "Case", "quantity": 1, "unitPrice": 19.99}
                  ],
                  "total": 918.99
                }
                """;

        Gson gson = new Gson();
        Order order = gson.fromJson(sampleJson, Order.class);

        System.out.println("Processing order: " + order.getOrderId());
        double realTotal = calculateRealTotal(order);
        System.out.printf("Calculated total: %.2f%n", realTotal);
        System.out.printf("JSON total:      %.2f%n", order.getTotal());

        if (isTotalValid(order)) {
            System.out.println("→ Total is VALID");
        } else {
            System.out.println("→ WARNING: Total mismatch!");
        }
    }
}
