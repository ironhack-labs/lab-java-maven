package ironhack.Orders;

import java.math.BigDecimal;

public class OrderItems {
    private String productName;
    private BigDecimal price;

    public OrderItems(String productName, BigDecimal price) {
        validateOrder(productName, price);
        this.productName = productName;
        this.price = price;
    }

    private void validateOrder(String productName, BigDecimal price) {
        if (productName == null) {
            throw new IllegalArgumentException("Name can't be null!");
        }

        if(price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price can't be null or zero!");
        }
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "[" + productName + ", " + price + "]";
    }
}
