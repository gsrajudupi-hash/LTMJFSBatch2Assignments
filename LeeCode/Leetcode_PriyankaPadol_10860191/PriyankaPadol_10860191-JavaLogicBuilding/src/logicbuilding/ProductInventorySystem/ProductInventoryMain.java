package logicbuilding.ProductInventorySystem;

public class ProductInventoryMain {

    public static void main(String[] args) {

        ProductInventory inventory =
                new ProductInventory();

        // Add products
        inventory.addProduct("Laptop", 10);
        inventory.addProduct("Mouse", 25);
        inventory.addProduct("Keyboard", 15);

        System.out.println();

        // Display inventory
        inventory.displayInventory();

        System.out.println();

        // Update product quantity
        inventory.updateQuantity("Laptop", 20);

        // Remove product
        inventory.removeProduct("Mouse");

        System.out.println();

        // Display final inventory
        inventory.displayInventory();
    }
}