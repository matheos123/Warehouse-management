## Files

| File | What it does |
|---|---|
| `Main.java` | Starts the program and shows all the menus (products, stock, suppliers, orders, reports). It reads user input and calls the `Warehouse`. |
| `Warehouse.java` | The "manager" class. Holds the lists of products, suppliers, orders and the stock log, and contains the business rules (stock in/out, creating orders, reports). |
| `Item.java` | Parent class with the `id` and `name` that every item has. |
| `Product.java` | A standard product (extends `Item`). Adds category, quantity, price and the stock methods `addStock()` and `removeStock()`. |
| `FragileProduct.java` | A product type that is handled with care (extends `Product`). Higher handling fee (5%). |
| `PerishableProduct.java` | A product type with an expiry date (extends `Product`). Highest handling fee (8%). |
| `Supplier.java` | Stores supplier details: ID, name, phone and location. |
| `Order.java` | Stores one customer order: customer, product, quantity, address and status. |
| `OrderStatus.java` | The allowed order statuses: `PENDING`, `SHIPPED`, `DELIVERED`, `CANCELLED`. |

## Menu

```
1. Manage Products     add, view, search, update, delete
2. Stock In / Out      receive stock, issue stock, low-stock alert, stock log
3. Manage Suppliers    add, view
4. Manage Orders       create, view, filter by status, update status
5. Reports             inventory value, low stock, orders by status, handling fee
0. Exit
```

## Class relationships

- **Inheritance:** `Product` extends `Item`; `FragileProduct` and `PerishableProduct` extend `Product`.
- **Aggregation:** `Warehouse` has `Product`s and `Supplier`s that are created outside and added to it.
- **Composition:** `Warehouse` creates and owns its `Order`s.
- **Association:** `Order` uses a `Product` and an `OrderStatus`; `Product` remembers its last `Supplier`; `Main` uses the `Warehouse`.

## How to run

Put all the `.java` files in one folder, then:

```
javac *.java
java Main
```

Requires JDK 8 or newer.