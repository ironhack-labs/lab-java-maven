package com.ironhack.logic;

import com.ironhack.orderdata.Order;
import com.ironhack.orderdata.OrderItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Order obyektləri üzərində biznes məntiqini tətbiq edir
 */
public class OrderCalculator {

    private static final Logger logger = LoggerFactory.getLogger(OrderCalculator.class);

    public static void main(String[] args) {
        // Test üçün nümunə order (hard-coded)
        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem("Book", 2, 10.0));
        items.add(new OrderItem("Pen", 5, 1.0));

        Order order = new Order("123", "John Doe", items, 25.0);

        double calculatedTotal = calculateOrderTotal(order);
        logger.info("Hesablanmış məbləğ : {}", calculatedTotal);

        List<OrderItem> expensive = filterExpensiveItems(order, 5.0);
        logger.info("Bahalı məhsullar (> 5.0): {}", expensive);

        // Yoxlama
        if (Math.abs(calculatedTotal - order.getTotal()) > 0.001) {
            logger.warn("Total uyğunsuzluğu! Hesab: {}, Verilmiş: {}", calculatedTotal, order.getTotal());
        } else {
            logger.info("Total düzgündür ✓");
        }
    }

    /**
     * Sifarişin ümumi məbləğini hesablayır (item-lərdən)
     */
    public static double calculateOrderTotal(Order order) {
        if (order == null || order.getItems() == null || order.getItems().isEmpty()) {
            logger.warn("Boş və ya null sifariş");
            return 0.0;
        }

        return order.getItems().stream()
                .mapToDouble(item -> item.getQuantity() * item.getPrice())
                .sum();
    }

    /**
     * Müəyyən qiymətdən bahalı məhsulları qaytarır
     */
    public static List<OrderItem> filterExpensiveItems(Order order, double minPrice) {
        if (order == null || order.getItems() == null) {
            return new ArrayList<>();
        }

        return order.getItems().stream()
                .filter(item -> item.getPrice() > minPrice)
                .toList();
    }
}