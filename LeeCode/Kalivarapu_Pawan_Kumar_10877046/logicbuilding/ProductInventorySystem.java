package logicbuilding;

import java.util.Map;
import java.util.TreeMap;

/**
 * Author  : Pawan Kumar
 * Date    : 04-12-2026
 * Time    : 23:43
 * Project : CoreJava
 *
 */

class ProductInventory {
    private final Map<String, Integer> inventory = new TreeMap<>();

    void addProduct(String name, int quantity) {
        if (inventory.containsKey(name)) {
            System.out.println("Product already exists: " + name);
            return;
        }
        inventory.put(name, quantity);
        System.out.println("Added product: " + name + " with quantity: " + quantity);
    }

    void updateQuantity(String name, int quantity) {
        if (!inventory.containsKey(name)) {
            System.out.println("Product not found: " + name);
            return;
        }
        inventory.put(name, quantity);
        System.out.println("Updated quantity for product: " + name + " to: " + quantity);
    }

    void removeProduct(String name) {
        if (inventory.remove(name) != null)
            System.out.println("Removed product: " + name);
        else
            System.out.println("Product not found: " + name);
    }

    Integer getQuantity(String name) {
        return inventory.get(name);
    }

    Map<String, Integer> getAllProducts() {
        return inventory;
    }
}



public class ProductInventorySystem {
    public static void main(String[] args) {

        ProductInventory inventory = new ProductInventory();

        inventory.addProduct("Laptop", 10);
        inventory.addProduct("Smartphone", 20);
        inventory.addProduct("Tablet", 15);

        System.out.println("All products: " + inventory.getAllProducts());

        inventory.updateQuantity("Laptop", 12);
        System.out.println("Quantity of Laptop: " + inventory.getQuantity("Laptop"));

        inventory.removeProduct("Tablet");
        System.out.println("All products after removal: " + inventory.getAllProducts());

    }
}
