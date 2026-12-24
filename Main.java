package shopease;
import java.util.Scanner;
import java.util.List;
import java.util.Locale;
public class Main {
    static Scanner input = new Scanner(System.in);
    static Store store = new Store();
    public static void viewProducts() {
        System.out.println("\n========== Products ==========");
        for (Product product : store.getCatalog()) {
            System.out.println("ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.printf(Locale.US, "Price: %.2f EGP%n", product.getBasePrice());
            System.out.println("Pricing Note: " + product.getPricingNote());
            System.out.println("----------------------");
        }
    }
    public static void createOrder() {
        System.out.print("Enter customer name: ");
        String name = input.nextLine();
        Order order = store.createOrder(name);
        System.out.println("Order created successfully!");
        System.out.println("Order ID: " + order.getOrderId());
    }
    public static void addProduct() {
        System.out.print("Enter Order ID: ");
        String orderId = input.nextLine();
        Order order = store.findOrder(orderId);
        System.out.print("Enter Product ID: ");
        String productId = input.nextLine();
        Product product = store.findProduct(productId);
        System.out.print("Enter quantity: ");
        int quantity = Integer.parseInt(input.nextLine().trim());
        OrderItem item = order.addItem(product, quantity);
        System.out.println("Product added successfully!");
        System.out.println("Quantity: " + item.getQuantity());
    }
    public static void removeProduct() {
        System.out.print("Enter Order ID: ");
        String orderId = input.nextLine();
        Order order = store.findOrder(orderId);
        System.out.print("Enter Product ID: ");
        String productId = input.nextLine();
        order.removeItem(productId);
        System.out.println("Product removed successfully!");
    }
    public static void viewOrderDetails() {
        System.out.print("Enter Order ID: ");
        String orderId = input.nextLine();
        Order order = store.findOrder(orderId);
        System.out.println("\n========== Order Details ==========");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Status: " + order.getStatus().getLabel());
        for (OrderItem item : order.getItems()) {
            System.out.println("Product: " + item.getProduct().getName());
            System.out.println("Quantity: " + item.getQuantity());
            System.out.printf(Locale.US, "Total: %.2f EGP%n", item.getTotal());
        }
        System.out.printf(Locale.US, "Order Total: %.2f EGP%n", order.calculateTotal());
        System.out.printf(Locale.US,
                "Payment Fee: %.2f EGP%n", order.getPaymentFee());
        if (!order.getPaymentMethodName().isEmpty()) {
            System.out.println("Payment Method: " + order.getPaymentMethodName());
            System.out.printf(Locale.US, "Amount Paid: %.2f EGP%n", order.getAmountPaid());
        }
    }
    public static void payForOrder() {
        System.out.print("Enter Order ID: ");
        String orderId = input.nextLine();
        Order order = store.findOrder(orderId);
        System.out.println("1. Cash on Delivery");
        System.out.println("2. Card");
        System.out.println("3. Wallet");
        System.out.print("Choose payment method: ");
        int choice = Integer.parseInt(input.nextLine().trim());
        PaymentMethod method;
        switch (choice) {
            case 1:
                method = new CashOnDelivery();
                break;
            case 2:
                System.out.print("Enter card number: ");
                String cardNumber = input.nextLine();
                System.out.print("Enter card holder name: ");
                String holderName = input.nextLine();
                System.out.print("Enter available limit: ");
                double limit = Double.parseDouble(input.nextLine().trim());
                method = new CardPayment(cardNumber, holderName, limit);
                break;
            case 3:
                System.out.print("Enter phone number: ");
                String phone = input.nextLine();
                System.out.print("Enter wallet balance: ");
                double balance = Double.parseDouble(input.nextLine().trim());
                method = new WalletPayment(phone, balance);
                break;
            default:
                System.out.println("Error: Invalid payment method.");
                return;
        }
        boolean success = order.pay(method);
        if (success) {
            System.out.println("Payment successful!");
            System.out.println("Payment Method: " + order.getPaymentMethodName());
            System.out.printf(Locale.US, "Payment Fee: %.2f EGP%n", order.getPaymentFee());

            System.out.printf(Locale.US, "Amount Paid: %.2f EGP%n", order.getAmountPaid());
        } else {
            System.out.println("Payment failed!");
        }
    }
    public static void shipOrder() {
        System.out.print("Enter Order ID: ");
        String orderId = input.nextLine();
        Order order = store.findOrder(orderId);
        order.ship();
        System.out.println("Order shipped successfully!");
    }
    public static void deliverOrder() {
        System.out.print("Enter Order ID: ");
        String orderId = input.nextLine();
        Order order = store.findOrder(orderId);
        order.deliver();
        System.out.println("Order delivered successfully!");
    }
    public static void cancelOrder() {
        System.out.print("Enter Order ID: ");
        String orderId = input.nextLine();
        Order order = store.findOrder(orderId);
        double refund = order.cancel();
        System.out.println("Order canceled successfully!");
        if (refund > 0) {
            System.out.printf(Locale.US, "Refund Amount: %.2f EGP%n", refund);
        }
    }
    public static void viewAllOrders() {
        List<Order> orders = store.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        for (Order order : orders) {
            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Customer: " + order.getCustomerName());
            System.out.println("Status: " + order.getStatus().getLabel());
            System.out.printf(Locale.US, "Total: %.2f EGP%n", order.calculateTotal());
            System.out.println("----------------------");
        }
    }
    public static void main(String[] args) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n========== ShopEase ==========");
            System.out.println("1. View products");
            System.out.println("2. Create new order");
            System.out.println("3. Add product to order");
            System.out.println("4. Remove product from order");
            System.out.println("5. View order details");
            System.out.println("6. Pay for order");
            System.out.println("7. Ship order");
            System.out.println("8. Mark order as delivered");
            System.out.println("9. Cancel order");
            System.out.println("10. View all orders");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            try {
                choice = Integer.parseInt(input.nextLine().trim());
                switch (choice) {
                    case 1:
                        viewProducts();
                        break;
                    case 2:
                        createOrder();
                        break;
                    case 3:
                        addProduct();
                        break;
                    case 4:
                        removeProduct();
                        break;
                    case 5:
                        viewOrderDetails();
                        break;
                    case 6:
                        payForOrder();
                        break;
                    case 7:
                        shipOrder();
                        break;
                    case 8:
                        deliverOrder();
                        break;
                    case 9:
                        cancelOrder();
                        break;
                    case 10:
                        viewAllOrders();
                        break;
                    case 0:
                        System.out.println("Thank you for using ShopEase!");
                        break;
                    default:
                        System.out.println("Error: Invalid option. Please choose a number from the menu.");
                }
            } catch (NumberFormatException e) {

                System.out.println("Error: Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}