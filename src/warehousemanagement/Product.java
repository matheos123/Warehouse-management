package warehousemanagement;

public class Product extends Item {

    private String category;
    private int quantity;
    private double price;
    private Supplier lastSupplier;

    public Product(String id, String name, String category, int quantity, double price) {
        super(id, name);               // call the parent constructor
        this.category = category;
        this.quantity = quantity;
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Supplier getLastSupplier() {
        return lastSupplier;
    }

    // Quantity has no setter on purpose: it can only change through addStock/removeStock,
    // so the rules (no negative stock) cannot be bypassed.
    public void addStock(int amount) {
        if (amount > 0) {
            quantity += amount;
        }
    }

    // Method OVERLOADING (compile-time polymorphism): same name, different parameters
    public void addStock(int amount, Supplier supplier) {
        addStock(amount);
        this.lastSupplier = supplier;
    }

    public boolean removeStock(int amount) {
        if (amount <= 0 || amount > quantity) {
            return false;
        }
        quantity -= amount;
        return true;
    }

    public double getTotalValue() {
        return quantity * price;
    }

    public boolean isLowStock(int limit) {
        return quantity < limit;
    }

    // Overrides the methods of Item (standard goods: 2% handling fee)
    @Override
    public double getHandlingFee() {
        return getTotalValue() * 0.02;
    }

    @Override
    public String getType() {
        return "Standard";
    }
}