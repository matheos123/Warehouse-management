package warehousemanagement;

public class FragileProduct extends Product {

    public FragileProduct(String id, String name, String category, int quantity, double price) {
        super(id, name, category, quantity, price);
    }

    // POLYMORPHISM (method overriding): same method name, different behaviour (5% fee)
    @Override
    public double getHandlingFee() {
        return getTotalValue() * 0.05;
    }

    @Override
    public String getType() {
        return "Fragile";
    }
}
