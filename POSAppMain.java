package pos;

import java.time.LocalDate;
import java.util.*;

public class POSAppMain {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();

        // Add Products
        Product laptop = new Electronics("E001", "Laptop", 50000, 10, 24, 18);
        Product tv = new Electronics("E002", "Smart TV", 30000, 3, 12, 18);
        Product milk = new Grocery("G001", "Milk", 50, 20, LocalDate.now().plusDays(2), "litre");
        Product rice = new Grocery("G002", "Rice", 60, 15, LocalDate.now().plusMonths(6), "kg");

        manager.addProduct(laptop);
        manager.addProduct(tv);
        manager.addProduct(milk);
        manager.addProduct(rice);

        // Show inventory
        manager.listProducts();

        // Build a cart
        Map<String, Integer> cart = new HashMap<>();
        cart.put("E001", 1); // Laptop
        cart.put("G001", 2); // Milk
        cart.put("E002", 1); // Smart TV

        // Generate Bill
        manager.generateBill(cart);

        // Reports
        manager.lowStockReport();
        manager.dailySalesReport();
    }
}