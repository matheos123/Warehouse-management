package warehousemanagement;

import java.util.*;

public class WarehouseManagement {

    private static final int MIN_MENU_CHOICE = 1;
    private static final int EXIT_CHOICE = 6;

    private final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        WarehouseManagement app = new WarehouseManagement();
        app.run();
    }

    public void run() {
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = readMenuChoice(MIN_MENU_CHOICE, EXIT_CHOICE);

            switch (choice) {
                case 1 ->
                    System.out.println("\n[Product Management] Feature not implemented yet.");
                case 2 ->
                    System.out.println("\n[Stock Operations] Feature not implemented yet.");
                case 3 ->
                    System.out.println("\n[Supplier Management] Feature not implemented yet.");
                case 4 ->
                    System.out.println("\n[Order and Delivery] Feature not implemented yet.");
                case 5 ->
                    System.out.println("\n[Reports] Feature not implemented yet.");
                case EXIT_CHOICE -> {
                    System.out.println("\nExiting Logistics and Warehouse Management System. Goodbye!");
                    running = false;
                }
            }
        }
        input.close();
    }

    private void displayMainMenu() {
        System.out.println("===========================================");
        System.out.println("  Logistics & Warehouse Management System");
        System.out.println("===========================================");
        System.out.println("1. Product Management");
        System.out.println("2. Stock Operations");
        System.out.println("3. Supplier Management");
        System.out.println("4. Order and Delivery");
        System.out.println("5. Reports");
        System.out.println("6. Exit");
        System.out.println("===========================================");
    }

    private int readMenuChoice(int min, int max) {
        while (true) {
            System.out.print("Enter your choice (" + min + "-" + max + "): ");
            if (!input.hasNext()) {
                return max;
            }

            if (!input.hasNextInt()) {
                input.nextLine();
                System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
                continue;
            }

            int choice = input.nextInt();
            input.nextLine();
            if (choice >= min && choice <= max) {
                return choice;
            }
            System.out.println("Invalid choice. Please enter a number between " + min + " and " + max + ".");
        }
    }
}
