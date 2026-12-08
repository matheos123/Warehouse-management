package warehousemanagement;

import java.util.*;

public class WarehouseManagement {

    private static final Scanner input = new Scanner(System.in);
    private static final Warehouse warehouse = new Warehouse();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Logistics and Warehouse Management System =====");
            System.out.println("1. Manage Products");
            System.out.println("2. Stock In / Stock Out");
            System.out.println("3. Manage Suppliers");
            System.out.println("4. Manage Orders");
            System.out.println("5. Reports");
            System.out.println("0. Exit");
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1: productMenu(); break;
                case 2: stockMenu(); break;
                case 3: supplierMenu(); break;
                case 4: orderMenu(); break;
                case 5: reportMenu(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    // ---------------- Product menu ----------------
    private static void productMenu() {
        int choice;
        do {
            System.out.println("\n--- Manage Products ---");
            System.out.println("1. Add product");
            System.out.println("2. View all products");
            System.out.println("3. Search product");
            System.out.println("4. Update product");
            System.out.println("5. Delete product");
            System.out.println("0. Back");
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1: addProduct(); break;
                case 2: printProducts(warehouse.getProducts()); break;
                case 3:
                    String keyword = readText("Enter product ID or name: ");
                    printProducts(warehouse.searchProducts(keyword));
                    break;
                case 4: updateProduct(); break;
                case 5:
                    String id = readText("Enter product ID to delete: ");
                    System.out.println(warehouse.deleteProduct(id) ? "Product deleted." : "Product not found.");
                    break;
                case 0: break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    private static void addProduct() {
        String id = readText("Product ID: ");
        String name = readText("Name: ");
        String category = readText("Category: ");
        int quantity = readInt("Quantity: ");
        double price = readDouble("Unit price: ");

        System.out.println("Type: 1. Standard  2. Fragile  3. Perishable");
        int type = readInt("Choose type: ");

        // The variable type is Product, but the object can be any child class (polymorphism)
        Product product;
        switch (type) {
            case 2:
                product = new FragileProduct(id, name, category, quantity, price);
                break;
            case 3:
                String expiry = readText("Expiry date: ");
                product = new PerishableProduct(id, name, category, quantity, price, expiry);
                break;
            default:
                product = new Product(id, name, category, quantity, price);
        }

        System.out.println(warehouse.addProduct(product)
                ? "Product added." : "A product with this ID already exists.");
    }

    private static void updateProduct() {
        Product product = warehouse.findProduct(readText("Enter product ID to update: "));
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }
        product.setName(readText("New name: "));
        product.setCategory(readText("New category: "));
        product.setPrice(readDouble("New unit price: "));
        System.out.println("Product updated. (Use Stock In / Stock Out to change quantity.)");
    }

    // ---------------- Stock menu ----------------
    private static void stockMenu() {
        int choice;
        do {
            System.out.println("\n--- Stock In / Stock Out ---");
            System.out.println("1. Receive stock (stock in)");
            System.out.println("2. Issue stock (stock out)");
            System.out.println("3. Low-stock alert");
            System.out.println("4. View stock log");
            System.out.println("0. Back");
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    String pid = readText("Product ID: ");
                    int qtyIn = readInt("Quantity received: ");
                    String sid = readText("Supplier ID: ");
                    System.out.println(warehouse.stockIn(pid, qtyIn, sid));
                    break;
                case 2:
                    String pid2 = readText("Product ID: ");
                    int qtyOut = readInt("Quantity to issue: ");
                    System.out.println(warehouse.stockOut(pid2, qtyOut));
                    break;
                case 3: showLowStock(); break;
                case 4:
                    ArrayList<String> log = warehouse.getStockLog();
                    System.out.println(log.isEmpty() ? "No stock movements yet." : "");
                    for (String line : log) {
                        System.out.println(line);
                    }
                    break;
                case 0: break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    // ---------------- Supplier menu ----------------
    private static void supplierMenu() {
        int choice;
        do {
            System.out.println("\n--- Manage Suppliers ---");
            System.out.println("1. Add supplier");
            System.out.println("2. View all suppliers");
            System.out.println("0. Back");
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    Supplier s = new Supplier(readText("Supplier ID: "), readText("Name: "),
                            readText("Phone: "), readText("Location: "));
                    System.out.println(warehouse.addSupplier(s)
                            ? "Supplier added." : "A supplier with this ID already exists.");
                    break;
                case 2:
                    ArrayList<Supplier> list = warehouse.getSuppliers();
                    if (list.isEmpty()) {
                        System.out.println("No suppliers yet.");
                        break;
                    }
                    System.out.printf("%-8s %-20s %-15s %-15s%n", "ID", "Name", "Phone", "Location");
                    for (Supplier sup : list) {
                        System.out.printf("%-8s %-20s %-15s %-15s%n",
                                sup.getId(), sup.getName(), sup.getPhone(), sup.getLocation());
                    }
                    break;
                case 0: break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    // ---------------- Order menu ----------------
    private static void orderMenu() {
        int choice;
        do {
            System.out.println("\n--- Manage Orders ---");
            System.out.println("1. Create order");
            System.out.println("2. View all orders");
            System.out.println("3. View orders by status");
            System.out.println("4. Update order status");
            System.out.println("0. Back");
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    String customer = readText("Customer name: ");
                    String pid = readText("Product ID: ");
                    int qty = readInt("Quantity: ");
                    String address = readText("Delivery address: ");
                    System.out.println(warehouse.createOrder(customer, pid, qty, address));
                    break;
                case 2: printOrders(warehouse.getOrders()); break;
                case 3:
                    OrderStatus status = readStatus();
                    if (status != null) {
                        printOrders(warehouse.getOrdersByStatus(status));
                    }
                    break;
                case 4:
                    int orderId = readInt("Order ID: ");
                    OrderStatus newStatus = readStatus();
                    if (newStatus != null) {
                        System.out.println(warehouse.updateOrderStatus(orderId, newStatus));
                    }
                    break;
                case 0: break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    // ---------------- Report menu ----------------
    private static void reportMenu() {
        int choice;
        do {
            System.out.println("\n--- Reports ---");
            System.out.println("1. Total inventory value");
            System.out.println("2. Low-stock items");
            System.out.println("3. Orders summary by status");
            System.out.println("4. Total handling fee");
            System.out.println("0. Back");
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    System.out.printf("Total inventory value: %.2f%n", warehouse.getTotalInventoryValue());
                    break;
                case 2: showLowStock(); break;
                case 3:
                    for (OrderStatus st : OrderStatus.values()) {
                        System.out.printf("%-10s : %d%n", st, warehouse.getOrdersByStatus(st).size());
                    }
                    break;
                case 4:
                    System.out.printf("Total handling fee: %.2f%n", warehouse.getTotalHandlingFee());
                    break;
                case 0: break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    // ---------------- Display helpers ----------------
    private static void printProducts(ArrayList<Product> list) {
        if (list.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        System.out.printf("%-8s %-18s %-11s %-14s %-8s %-10s%n",
                "ID", "Name", "Type", "Category", "Qty", "Price");
        System.out.println("--------------------------------------------------------------------");
        for (Product p : list) {
            System.out.printf("%-8s %-18s %-11s %-14s %-8d %-10.2f%n",
                    p.getId(), p.getName(), p.getType(), p.getCategory(), p.getQuantity(), p.getPrice());
        }
    }

    private static void printOrders(ArrayList<Order> list) {
        if (list.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        System.out.printf("%-6s %-16s %-16s %-6s %-12s %-16s%n",
                "Order", "Customer", "Product", "Qty", "Status", "Address");
        System.out.println("-------------------------------------------------------------------------");
        for (Order o : list) {
            System.out.printf("%-6d %-16s %-16s %-6d %-12s %-16s%n",
                    o.getId(), o.getCustomerName(), o.getProduct().getName(),
                    o.getQuantity(), o.getStatus(), o.getAddress());
        }
    }

    private static void showLowStock() {
        ArrayList<Product> low = warehouse.getLowStockProducts();
        System.out.println("Products below " + Warehouse.LOW_STOCK_LIMIT + " units:");
        printProducts(low);
    }

    private static OrderStatus readStatus() {
        System.out.println("1. Pending  2. Shipped  3. Delivered  4. Cancelled");
        int choice = readInt("Choose status: ");
        switch (choice) {
            case 1: return OrderStatus.PENDING;
            case 2: return OrderStatus.SHIPPED;
            case 3: return OrderStatus.DELIVERED;
            case 4: return OrderStatus.CANCELLED;
            default:
                System.out.println("Invalid status.");
                return null;
        }
    }

    // ---------------- Input helpers (keep asking until the input is valid) ----------------
    private static String readText(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
