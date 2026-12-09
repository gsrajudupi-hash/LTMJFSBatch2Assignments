package logicbuilding;

import java.util.TreeMap;

public class ProductInventory {
    private final TreeMap<String, Integer> inventory = new TreeMap<>();

    public void addProduct(String product, int quantity)
    {
        if (inventory.containsKey(product))
        {
            System.out.println("Product already exists: " + product);
            return;
        }
        inventory.put(product, quantity);
        System.out.println("Added product: " + product + " with quantity: " + quantity);
    }

    public void updateQuantity(String product, int quantity)
    {
        if (!inventory.containsKey(product))
        {
            System.out.println("Product not found: " + product);
            return;
        }
        inventory.put(product, quantity);
        System.out.println("Updated product: " + product + " to quantity: " + quantity);
    }

    public void removeProduct(String product)
    {
        if (inventory.remove(product) == null)
        {
            System.out.println("Product not found: " + product);
            return;
        }
        System.out.println("Removed product: " + product);
    }

    public void getQuantity(String product)
    {
        Integer quantity = inventory.get(product);
        if (quantity == null)
        {
            System.out.println("Product not found: " + product);
            return;
        }
        System.out.println("Quantity of " + product + ": " + quantity);
    }

    public static void main(String[] args)
    {
        ProductInventory inventory = new ProductInventory();
        inventory.addProduct("Laptop", 10);
        inventory.addProduct("Smartphone", 20);
        inventory.addProduct("Laptop", 15);
        inventory.updateQuantity("Laptop", 12);
        inventory.updateQuantity("Tablet", 5);
        inventory.getQuantity("Laptop");
        inventory.removeProduct("Smartphone");
        inventory.removeProduct("Tablet");
        inventory.getQuantity("Smartphone");
    }
}
