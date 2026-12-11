package ProductInventorySystem;

import java.util.TreeMap;

public class ProductInventory {

	TreeMap<String, Integer> products = new TreeMap<>();

	// Add product
	public void addProduct(String name, int quantity) {

		if (products.containsKey(name)) {
			System.out.println("Product already exists: " + name);
		} else {
			products.put(name, quantity);
			System.out.println("Added product: " + name + " with quantity: " + quantity);
		}
	}

	// Update product quantity
	public void updateQuantity(String name, int quantity) {

		if (products.containsKey(name)) {
			products.put(name, quantity);
			System.out.println("Updated quantity for product: " + name + " to: " + quantity);
		} else {
			System.out.println("Product not found: " + name);
		}
	}

	// Remove product
	public void removeProduct(String name) {

		if (products.containsKey(name)) {
			products.remove(name);
			System.out.println("Removed product: " + name);
		} else {
			System.out.println("Product not found: " + name);
		}
	}

	// Get product quantity
	public Integer getQuantity(String name) {
		return products.get(name);
	}

	// Get all products
	public TreeMap<String, Integer> getAllProducts() {
		return new TreeMap<>(products);
	}

}
