package pos;

public class Product {
    protected String id;
    protected String name;
    protected double basePrice;
    protected int stockQty;

    public Product(String id, String name, double basePrice, int stockQty) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.stockQty = stockQty;
    }

    // Getters & Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public int getStockQty() { return stockQty; }

    protected void setStockQty(int qty) { this.stockQty = qty; }
    protected void setBasePrice(double price) { this.basePrice = price; }

    // Encapsulation: stock handling
    public void addStock(int qty) { this.stockQty += qty; }

    public boolean reduceStock(int qty) {
        if (qty <= stockQty) {
            stockQty -= qty;
            return true;
        }
        return false;
    }

    // Discount - Overloading
    public double priceAfterDiscount(double percent) {
        return basePrice - (basePrice * percent / 100.0);
    }

    public double priceAfterDiscount(String coupon) {
        if (coupon.equalsIgnoreCase("SAVE10")) {
            return basePrice * 0.9;
        }
        return basePrice;
    }

    // Tax/discount rules (to be overridden)
    public double finalPrice(int qty) {
        return basePrice * qty;
    }

    public String details() {
        return id + " - " + name + " | Price: " + basePrice + " | Stock: " + stockQty;
    }
}