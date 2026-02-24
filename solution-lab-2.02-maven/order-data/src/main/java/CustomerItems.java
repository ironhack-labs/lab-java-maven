public class CustomerItems {

    private int amount;
    private String itemType;
    private double price;

    public CustomerItems(int amount, String itemType, double price) {
        this.amount = amount;
        this.itemType = itemType;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getItemType() {
        return itemType;
    }

    public int getAmount() {
        return amount;
    }


}
