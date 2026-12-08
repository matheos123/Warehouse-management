package warehousemanagement;

import java.util.ArrayList;


 
public class Warehouse {

    public static final int LOW_STOCK_LIMIT = 10;

    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<Supplier> suppliers = new ArrayList<>();
    private ArrayList<Order> orders = new ArrayList<>();
    private ArrayList<String> stockLog = new ArrayList<>();

    // ---------------- Products ----------------
    public boolean addProduct(Product product) {
        if (findProduct(product.getId()) != null) {
            return false;                       // FR8: no duplicate IDs
        }
        products.add(product);
        return true;
    }

    public Product findProduct(String id) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Product> searchProducts(String keyword) {
        ArrayList<Product> found = new ArrayList<>();
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(keyword)
                    || p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                found.add(p);
            }
        }
        return found;
    }

    public boolean deleteProduct(String id) {
        Product p = findProduct(id);
        if (p == null) {
            return false;
        }
        products.remove(p);
        return true;
    }

    public ArrayList<Product> getProducts() {
        return new ArrayList<>(products);       // a copy, so outside code cannot edit our list
    }

    public ArrayList<Product> getLowStockProducts() {
        ArrayList<Product> low = new ArrayList<>();
        for (Product p : products) {
            if (p.isLowStock(LOW_STOCK_LIMIT)) {
                low.add(p);
            }
        }
        return low;
    }

    // ---------------- Suppliers ----------------
    public boolean addSupplier(Supplier supplier) {
        if (findSupplier(supplier.getId()) != null) {
            return false;
        }
        suppliers.add(supplier);
        return true;
    }

    public Supplier findSupplier(String id) {
        for (Supplier s : suppliers) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public ArrayList<Supplier> getSuppliers() {
        return new ArrayList<>(suppliers);
    }

    // ---------------- Stock operations ----------------
    public String stockIn(String productId, int qty, String supplierId) {
        Product p = findProduct(productId);
        if (p == null) {
            return "Product not found.";
        }
        Supplier s = findSupplier(supplierId);
        if (s == null) {
            return "Supplier not found.";
        }
        if (qty <= 0) {
            return "Quantity must be greater than zero.";
        }
        p.addStock(qty, s);
        stockLog.add("IN  | " + p.getId() + " | " + qty + " | Supplier: " + s.getName());
        return "Stock received. New quantity of " + p.getName() + ": " + p.getQuantity();
    }

    public String stockOut(String productId, int qty) {
        Product p = findProduct(productId);
        if (p == null) {
            return "Product not found.";
        }
        if (!p.removeStock(qty)) {              // FR11: cannot issue more than available
            return "Not enough stock (available: " + p.getQuantity() + ") or invalid quantity.";
        }
        stockLog.add("OUT | " + p.getId() + " | " + qty);
        String msg = "Stock issued. New quantity of " + p.getName() + ": " + p.getQuantity();
        if (p.isLowStock(LOW_STOCK_LIMIT)) {
            msg += "\nWARNING: low stock!";
        }
        return msg;
    }

    public ArrayList<String> getStockLog() {
        return new ArrayList<>(stockLog);
    }

    // ---------------- Orders ----------------
    public String createOrder(String customer, String productId, int qty, String address) {
        Product p = findProduct(productId);
        if (p == null) {
            return "Product not found.";
        }
        if (!p.removeStock(qty)) {              // FR16: an order reduces the stock
            return "Not enough stock (available: " + p.getQuantity() + ") or invalid quantity.";
        }
        Order order = new Order(customer, p, qty, address);
        orders.add(order);
        return "Order #" + order.getId() + " created (status: PENDING).";
    }

    public Order findOrder(int id) {
        for (Order o : orders) {
            if (o.getId() == id) {
                return o;
            }
        }
        return null;
    }

    public String updateOrderStatus(int orderId, OrderStatus newStatus) {
        Order o = findOrder(orderId);
        if (o == null) {
            return "Order not found.";
        }
        if (o.getStatus() == OrderStatus.DELIVERED || o.getStatus() == OrderStatus.CANCELLED) {
            return "This order is already " + o.getStatus() + " and cannot be changed.";
        }
        if (newStatus == OrderStatus.CANCELLED) {
            o.getProduct().addStock(o.getQuantity());   // FR19: cancelled quantity returns to stock
        }
        o.setStatus(newStatus);
        return "Order #" + o.getId() + " is now " + newStatus + ".";
    }

    public ArrayList<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    public ArrayList<Order> getOrdersByStatus(OrderStatus status) {
        ArrayList<Order> found = new ArrayList<>();
        for (Order o : orders) {
            if (o.getStatus() == status) {
                found.add(o);
            }
        }
        return found;
    }

    // ---------------- Reports ----------------
    public double getTotalInventoryValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getTotalValue();
        }
        return total;
    }

    // POLYMORPHISM in action: each product's own getHandlingFee() runs,
    // even though the list type is just Product.
    public double getTotalHandlingFee() {
        double total = 0;
        for (Product p : products) {
            total += p.getHandlingFee();
        }
        return total;
    }
}
