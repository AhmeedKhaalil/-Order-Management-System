package shopease;
import java.util.ArrayList;
import java.util.List;
public class Store {
    private ArrayList<Product> catalog = new ArrayList<>();
    private ArrayList<Order> orders = new ArrayList<>();
    private int nextOrderNumber = 1001;

    public Store() {
            catalog.add(new RegularProduct("P1", "Wireless Mouse", 350.00));
            catalog.add(new BulkProduct("P2", "USB-C Cable", 120.00, 5, 10));
            catalog.add(new FragileProduct("P3", "Glass Vase", 480.00, 30.00));
            catalog.add(new BulkProduct("P4", "Notebook A5", 45.00, 10, 15));
            catalog.add(new RegularProduct("P5", "Desk Lamp", 900.00));
            catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260.00, 20.00
            ));
        }
    public List<Product> getCatalog() {
        return List.copyOf(catalog);
    }
    public Product findProduct(String productId) {
        if (productId != null) {
            productId = productId.trim();
            for (Product product : catalog) {
                if (product.getId().equalsIgnoreCase(productId)) {
                    return product;
                }
            }
        }
        throw new IllegalArgumentException("Product not found: " + productId);
    }
    public Order createOrder(String customerName) {
        String id = "ORD-" + nextOrderNumber;
        Order newOrder = new Order(id, customerName);
        orders.add(newOrder);
        nextOrderNumber++;
        return newOrder;
    }
    public Order findOrder(String orderId) {
        if (orderId != null) {
            orderId = orderId.trim();
            for (Order order : orders) {
                if (order.getOrderId().equalsIgnoreCase(orderId)) {
                    return order;
                }
            }
        }
        throw new IllegalArgumentException("Order not found: " + orderId);
    }
    public List<Order> getAllOrders() {
        return List.copyOf(orders);
    }
}