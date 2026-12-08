
package warehousemanagement;


public class Order {

    private static int nextId = 1;       // shared counter, gives every order a unique ID

    private int id;
    private String customerName;
    private Product product;
    private int quantity;
    private String address;
    private OrderStatus status;

    Order(String customerName, Product product, int quantity, String address) {
        this.id = nextId++;
        this.customerName = customerName;
        this.product = product;
        this.quantity = quantity;
        this.address = address;
        this.status = OrderStatus.PENDING;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getAddress() {
        return address;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
