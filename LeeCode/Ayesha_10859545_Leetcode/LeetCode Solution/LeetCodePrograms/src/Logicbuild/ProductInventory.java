package Logicbuild;
import java.util.Map;
import java.util.TreeMap;
class Inventory {

    TreeMap<String, Integer> products = new TreeMap<>();

    void addProduct(String name, int quantity) {

        if (products.containsKey(name)) {
            System.out.println("Product already exists: " + name);
        } else {
            products.put(name, quantity);
            System.out.println("Added product: " + name
                    + " with quantity: " + quantity);
        }
    }

    void updateQuantity(String name, int quantity) {

        if (products.containsKey(name)) {
            products.put(name, quantity);
            System.out.println("Updated quantity for product: "
                    + name + " to: " + quantity);
        } else {
            System.out.println("Product not found: " + name);
        }
    }

    void removeProduct(String name) {

        if (products.containsKey(name)) {
            products.remove(name);
            System.out.println("Removed product: " + name);
        } else {
            System.out.println("Product not found: " + name);
        }
    }

    Integer getQuantity(String name) {
        return products.get(name);
    }

    Map<String, Integer> getAllProducts() {
        return new TreeMap<>(products);
    }
}

public class ProductInventory {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        inventory.addProduct("Laptop", 10);
        inventory.addProduct("Smartphone", 20);
        inventory.addProduct("Laptop", 15);

        inventory.updateQuantity("Laptop", 25);
        inventory.updateQuantity("Tablet", 30);

        inventory.removeProduct("Smartphone");
        inventory.removeProduct("Camera");

        System.out.println("Quantity for Laptop: "
                + inventory.getQuantity("Laptop"));

        System.out.println("Quantity for Smartphone: "
                + inventory.getQuantity("Smartphone"));

        System.out.println("All product quantities: "
                + inventory.getAllProducts());
    }
}