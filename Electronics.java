package pos;

public class Electronics extends Product {
    private int warrantyMonths;
    private double gstRate; // e.g. 18%

    public Electronics(String id, String name, double basePrice, int stockQty,
                       int warrantyMonths, double gstRate) {
        super(id, name, basePrice, stockQty);
        this.warrantyMonths = warrantyMonths;
        this.gstRate = gstRate;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
    public double getGstRate() { return gstRate; }

    @Override
    public double finalPrice(int qty) {
        double subtotal = basePrice * qty;
        return subtotal + (subtotal * gstRate / 100.0); // GST added
    }

    @Override
    public String details() {
        return super.details() + " | Warranty: " + warrantyMonths + " months | GST: " + gstRate + "%";
    }
}