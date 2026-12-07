package warehousemanagement;

public class Supplier {
    private String id;
    private String name;
    private String phone;
    private String location;

    public Supplier(String id, String name, String phone, String location) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getLocation() {
        return location;
    }
}