package javaLogicBuilder.solutions;

import java.util.Map;
import java.util.TreeMap;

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
		inventory.addProduct("Laptop", 15);

		System.out.println("---");
		inventory.updateQuantity("Laptop", 25);
		inventory.updateQuantity("Tablet", 30);
		inventory.removeProduct("Smartphone");
		inventory.removeProduct("Camera");
		System.out.println("Quantity for Laptop: " + inventory.getQuantity("Laptop"));
		System.out.println("Quantity for Smartphone: " + inventory.getQuantity("Smartphone"));
		System.out.println("All product quantities: " + inventory.getAllProducts());
	}
}
