package pos;

import java.util.*;

public class InventoryManager {
    private List<Product> products = new ArrayList<>();
    private double dailySales = 0.0;

    // Add or remove products
    public void addProduct(Product p) { products.add(p); }
    public void removeProduct(String id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    public Product findProduct(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) return p;
        }
        return null;
    }

    public void updateStock(String id, int qty) {
        Product p = findProduct(id);
        if (p != null) p.addStock(qty);
    }

    // Billing
    public double generateBill(Map<String, Integer> cart) {
        double total = 0.0;
        System.out.println("\n===== BILL =====");
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            Product p = findProduct(entry.getKey());
            int qty = entry.getValue();
            if (p != null && p.reduceStock(qty)) {
                double price = p.finalPrice(qty);
                total += price;
                System.out.println(p.getName() + " x " + qty + " = " + price);
            } else {
                System.out.println("Product " + entry.getKey() + " not available in requested qty.");
            }
        }
        System.out.println("TOTAL = " + total);
        dailySales += total;
        return total;
    }

    // Reports
    public void lowStockReport() {
        System.out.println("\n--- Low Stock Report ---");
        for (Product p : products) {
            if (p.getStockQty() < 5) {
                System.out.println(p.details());
            }
        }
    }

    public void dailySalesReport() {
        System.out.println("\n--- Daily Sales Report ---");
        System.out.println("Total Sales = " + dailySales);
    }

    public void listProducts() {
        System.out.println("\n--- Inventory ---");
        for (Product p : products) {
            System.out.println(p.details());
        }
    }
}