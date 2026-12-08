package LogicBuilding;

import java.util.Map;
import java.util.TreeMap;

public class ProductInventorySystem {

    class Inventory{
        TreeMap<String, Integer> products = new TreeMap<>();

        public void addProduct(String productName, int quantity) {
           if(products.containsKey(productName)){
                products.put(productName, products.get(productName) + quantity);
            } else {
                products.put(productName, quantity);
            }
           }


        public void updateProductQuantity(String productName, int quantity) {
            if(products.containsKey(productName)){
                products.put(productName, quantity);
                System.out.println("Product quantity updated successfully.");
            } else {
                System.out.println("Product not found in inventory.");
            }
        }

        public void removeProduct(String productName) {
            if(products.containsKey(productName)){
                products.remove(productName);
                System.out.println("Product removed successfully.");
            } else {
                System.out.println("Product not found in inventory.");
            }
        }

        public Integer getQuantity(String productName) {
            return products.get(productName);
        }

        public Map<String, Integer> getAllProducts() {
            return products;
        }
    }

    public static void main(String[] args) {
        ProductInventorySystem inventorySystem = new ProductInventorySystem();
        Inventory inventory = inventorySystem.new Inventory();

        inventory.addProduct("Apple", 50);
        inventory.addProduct("Banana", 30);
        inventory.addProduct("Orange", 20);

        System.out.println("All Products: " + inventory.getAllProducts());

        inventory.updateProductQuantity("Banana", 40);

        System.out.println("Updated Products: " + inventory.getAllProducts());

        inventory.removeProduct("Orange");

        System.out.println("Final Products: " + inventory.getAllProducts());
    }

}
