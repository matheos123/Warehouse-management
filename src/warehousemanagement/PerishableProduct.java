package warehousemanagement;
public class PerishableProduct extends Product {

    private String expiryDate;

    public PerishableProduct(String id, String name, String category, int quantity,
                             double price, String expiryDate) {
        super(id, name, category, quantity, price);
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    // POLYMORPHISM (method overriding): perishable goods cost more to handle (8%)
    @Override
    public double getHandlingFee() {
        return getTotalValue() * 0.08;
    }

    @Override
    public String getType() {
        return "Perishable";
    }
}