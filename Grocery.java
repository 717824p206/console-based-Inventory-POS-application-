package pos;

import java.time.LocalDate;

public class Grocery extends Product {
    private LocalDate expiryDate;
    private String unitType; // e.g. "kg", "litre"

    public Grocery(String id, String name, double basePrice, int stockQty,
                   LocalDate expiryDate, String unitType) {
        super(id, name, basePrice, stockQty);
        this.expiryDate = expiryDate;
        this.unitType = unitType;
    }

    public LocalDate getExpiryDate() { return expiryDate; }
    public String getUnitType() { return unitType; }

    @Override
    public double finalPrice(int qty) {
        double subtotal = basePrice * qty;
        if (expiryDate.isBefore(LocalDate.now().plusDays(3))) {
            subtotal *= 0.8; // 20% discount for near expiry
        }
        return subtotal;
    }

    @Override
    public String details() {
        return super.details() + " | Expiry: " + expiryDate + " | Unit: " + unitType;
    }
}