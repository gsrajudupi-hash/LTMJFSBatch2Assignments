package logic;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:2:30:46 PM
* ProjectName	:JavaLogicBuilding
*/
public class ProductInventorySystem {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductInventory inventory = new ProductInventory();

        while (true) {

            System.out.println("\n===== Product Inventory System =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product Quantity");
            System.out.println("3. Remove Product");
            System.out.println("4. Get Product Quantity");
            System.out.println("5. Display All Products");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter product name: ");
                    String productName = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    inventory.addProduct(productName, quantity);
                    break;

                case 2:
                    System.out.print("Enter product name: ");
                    String updateProduct = sc.nextLine();

                    System.out.print("Enter new quantity: ");
                    int newQuantity = sc.nextInt();
                    sc.nextLine();

                    inventory.updateQuantity(updateProduct, newQuantity);
                    break;

                case 3:
                    System.out.print("Enter product name to remove: ");
                    String removeProduct = sc.nextLine();

                    inventory.removeProduct(removeProduct);
                    break;

                case 4:
                    System.out.print("Enter product name: ");
                    String searchProduct = sc.nextLine();

                    System.out.println("Quantity for "
                            + searchProduct + ": "
                            + inventory.getQuantity(searchProduct));
                    break;

                case 5:
                    System.out.println("All product quantities: "
                            + inventory.getAllProducts());
                    break;

                case 6:
                    System.out.println("Exiting Product Inventory System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
