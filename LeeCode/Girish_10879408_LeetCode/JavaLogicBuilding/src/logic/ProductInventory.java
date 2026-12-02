package logic;

import java.util.Map;
import java.util.TreeMap;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:23:51 PM
* ProjectName	:JavaLogicBuilding
*/
public class ProductInventory {

	private TreeMap<String, Integer> products = new TreeMap<>();

    // Add a new product
    public void addProduct(String productName, int quantity) {

        if (products.containsKey(productName)) {
            System.out.println("Product already exists: " + productName);
        } else {
            products.put(productName, quantity);
            System.out.println("Added product: " + productName
                    + " with quantity: " + quantity);
        }
    }

    // Update quantity of an existing product
    public void updateQuantity(String productName, int quantity) {

        if (products.containsKey(productName)) {
            products.put(productName, quantity);
            System.out.println("Updated quantity for product: "
                    + productName + " to: " + quantity);
        } else {
            System.out.println("Product not found: " + productName);
        }
    }

    // Remove a product
    public void removeProduct(String productName) {

        if (products.containsKey(productName)) {
            products.remove(productName);
            System.out.println("Removed product: " + productName);
        } else {
            System.out.println("Product not found: " + productName);
        }
    }

    // Get quantity of a product
    public Integer getQuantity(String productName) {
        return products.get(productName);
    }

    // Get all products
    public Map<String, Integer> getAllProducts() {
        return products;
    }
}

