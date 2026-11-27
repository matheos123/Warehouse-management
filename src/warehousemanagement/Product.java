package warehousemanagement;

public class Product {

    private static final int LOW_STOCK_THRESHOLD = 10;
    private static final double STANDARD_HANDLING_FEE_RATE = 0.02;

    private final String id;
    private String name;
    private String category;
    private int quantity;
    private double unitPrice;

    public Product(String id, String name, String category, int quantity, double unitPrice) {
        this.id = id == null ? "" : id.trim();
        this.name = name == null ? "" : name.trim();
        this.category = category == null ? "" : category.trim();
        /**
         * Math.max(a, b) returns whichever of the two numbers is larger.
         * Math.max(0, quantity) prevents negative stock: if quantity is -5,
         * this.quantity becomes 0; if quantity is 20, it stays 20.
         */
        this.quantity = Math.max(0, quantity);
        this.unitPrice = Math.max(0.0, unitPrice);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category != null && !category.trim().isEmpty()) {
            this.category = category.trim();
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice >= 0) {
            this.unitPrice = unitPrice;
        }
    }

    public boolean addStock(int amount) {
        if (amount <= 0) {
            return false;
        }
        this.quantity += amount;
        return true;
    }

    public boolean reduceStock(int amount) {
        if (amount <= 0 || amount > this.quantity) {
            return false;
        }
        this.quantity -= amount;
        return true;
    }

    public boolean isLowStock() {
        return this.quantity < LOW_STOCK_THRESHOLD;
    }

    public double getStockValue() {
        return this.quantity * this.unitPrice;
    }

    public double getHandlingFee() {
        return getStockValue() * getHandlingFeeRate();
    }

    public String getDetails() {
        return "-";
    }

    public String getTypeName() {
        return "Standard";
    }

    public double getHandlingFeeRate() {
        return STANDARD_HANDLING_FEE_RATE;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-20s | %-14s | %-10s | %8d | %10.2f | %-12s",
                id, name, category, getTypeName(), quantity, unitPrice, getDetails());
    }
}
