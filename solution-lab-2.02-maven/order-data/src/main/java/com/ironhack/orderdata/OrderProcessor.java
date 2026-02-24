package com.ironhack.orderdata;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * JSON sifariş məlumatlarını classpath-dən oxuyur və Order obyektinə çevirir.
 */
public class OrderProcessor {

    private static final Logger logger = LoggerFactory.getLogger(OrderProcessor.class);
    private static final Gson gson = new Gson();

    public static void main(String[] args) {
        String resourceName = "sample-order.json";

        logger.info("Sifariş JSON-u yüklənir: {}", resourceName);

        try {
            Order order = parseOrderFromClasspath(resourceName);
            logger.info("Sifariş uğurla oxundu: {}", order);

            // Əlavə olaraq hesablanmış totalı da yoxlaya bilərik
            double calculated = order.getItems().stream()
                    .mapToDouble(item -> item.getQuantity() * item.getPrice())
                    .sum();
            logger.info("JSON-dakı total: {}, hesablanmış: {}", order.getTotal(), calculated);

        } catch (IOException e) {
            logger.error("Fayl oxunmadı: {}", resourceName, e);
        } catch (JsonSyntaxException e) {
            logger.error("JSON formatı səhvdir", e);
        } catch (Exception e) {
            logger.error("Gözlənilməz xəta", e);
        }
    }

    public static Order parseOrderFromClasspath(String resourceName) throws IOException {
        ClassLoader classLoader = OrderProcessor.class.getClassLoader();
        InputStream inputStream = classLoader.getResourceAsStream(resourceName);

        if (inputStream == null) {
            throw new IOException("Fayl tapılmadı: " + resourceName +
                    "\nYer: src/main/resources/" + resourceName);
        }

        try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
            Order order = gson.fromJson(reader, Order.class);
            if (order == null) {
                throw new IOException("JSON boşdur və ya parse olunmadı");
            }
            return order;
        }
    }
}