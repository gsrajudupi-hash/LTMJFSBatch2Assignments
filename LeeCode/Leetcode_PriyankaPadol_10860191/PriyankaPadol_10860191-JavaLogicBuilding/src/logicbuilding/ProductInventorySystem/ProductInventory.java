package logicbuilding.ProductInventorySystem;

import java.util.Map;
import java.util.TreeMap;

public class ProductInventory {

    private TreeMap<String, Integer> inventory;

    public ProductInventory() {
        inventory = new TreeMap<>();
    }

    // Add product
    public void addProduct(String productName, int quantity) {

        inventory.put(productName, quantity);

        System.out.println(
                "Added product: " + productName
                + ", Quantity: " + quantity
        );
    }

    // Update quantity
    public void updateQuantity(String productName, int quantity) {

        if (inventory.containsKey(productName)) {

            inventory.put(productName, quantity);

            System.out.println(
                    "Updated product: " + productName
                    + ", Quantity: " + quantity
            );

        } else {

            System.out.println(
                    "Product not found: " + productName
            );
        }
    }

    // Remove product
    public void removeProduct(String productName) {

        if (inventory.containsKey(productName)) {

            inventory.remove(productName);

            System.out.println(
                    "Removed product: " + productName
            );

        } else {

            System.out.println(
                    "Product not found: " + productName
            );
        }
    }

    // Display all products
    public void displayInventory() {

        System.out.println("Product Inventory:");

        for (Map.Entry<String, Integer> entry
                : inventory.entrySet()) {

            System.out.println(
                    entry.getKey()
                    + " -> "
                    + entry.getValue()
            );
        }
    }
}