package ProductInventorySystem;

public class ProductInventoryDemo {


	    public static void main(String[] args) {

	        ProductInventory inventory = new ProductInventory();

	        // Add products
	        inventory.addProduct("Laptop", 10);
	        inventory.addProduct("Smartphone", 20);
	        inventory.addProduct("Laptop", 15);

	        // Update quantities
	        inventory.updateQuantity("Laptop", 25);
	        inventory.updateQuantity("Tablet", 30);

	        // Remove products
	        inventory.removeProduct("Smartphone");
	        inventory.removeProduct("Camera");

	        // Get product quantities
	        System.out.println("Quantity for Laptop: " +
	                inventory.getQuantity("Laptop"));

	        System.out.println("Quantity for Smartphone: " +
	                inventory.getQuantity("Smartphone"));

	        // Display all products
	        System.out.println("All product quantities: " +
	                inventory.getAllProducts());
	    }

}
