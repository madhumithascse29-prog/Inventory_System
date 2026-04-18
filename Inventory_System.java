import java.util.HashMap;
import java.util.Scanner;
import java.util.InputMismatchException;

class Product {
    private int id;
    private String name;
    private int quantity;
    private double price;

    public Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void display() {
        System.out.println("-----------------------------");
        System.out.println("Product ID : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Quantity   : " + quantity);
        System.out.println("Price      : " + price);
    }
}

public class InventorySystem {
    public static void main(String[] args) {

        HashMap<Integer, Product> inventory = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Stock");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");

            try {
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        try {
                            System.out.print("Enter Product ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Product Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Quantity: ");
                            int qty = sc.nextInt();

                            System.out.print("Enter Price: ");
                            double price = sc.nextDouble();

                            if (inventory.containsKey(id)) {
                                System.out.println("Product ID already exists.");
                            } else {
                                Product p = new Product(id, name, qty, price);
                                inventory.put(id, p);
                                System.out.println("Product added successfully.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input!");
                            sc.nextLine();
                        }
                        break;

                    case 2:
                        if (inventory.isEmpty()) {
                            System.out.println("Inventory is empty.");
                        } else {
                            for (Product p : inventory.values()) {
                                p.display();
                            }
                        }
                        break;

                    case 3:
                        try {
                            System.out.print("Enter Product ID to search: ");
                            int searchId = sc.nextInt();

                            if (inventory.containsKey(searchId)) {
                                inventory.get(searchId).display();
                            } else {
                                System.out.println("Product not found.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid ID entered.");
                            sc.nextLine();
                        }
                        break;

                    case 4:
                        try {
                            System.out.print("Enter Product ID: ");
                            int updateId = sc.nextInt();

                            if (inventory.containsKey(updateId)) {
                                System.out.print("Enter New Quantity: ");
                                int newQty = sc.nextInt();
                                inventory.get(updateId).setQuantity(newQty);
                                System.out.println("Stock updated successfully.");
                            } else {
                                System.out.println("Product not found.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input!");
                            sc.nextLine();
                        }
                        break;

                    case 5:
                        try {
                            System.out.print("Enter Product ID to delete: ");
                            int deleteId = sc.nextInt();

                            if (inventory.containsKey(deleteId)) {
                                inventory.remove(deleteId);
                                System.out.println("Product removed successfully.");
                            } else {
                                System.out.println("Product not found.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid ID!");
                            sc.nextLine();
                        }
                        break;

                    case 6:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Enter valid number.");
                sc.nextLine();
            }

        } while (choice != 6);

        sc.close();
    }
}