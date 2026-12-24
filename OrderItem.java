package shopease;

public class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        if (product == null) {
            throw new NullPointerException("Product cannot be null");
        }
        if (quantity < 0||quantity > 50) {
            throw new IllegalArgumentException("Quantity must be between 0 and 50");
        }
        this.product = product;
        this.quantity = quantity;
    }


    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal(){
        return product.calculateItemTotal(quantity);
    }
    public void increaseQuantity(int extra) {

        if(extra < 1) {
            throw new IllegalArgumentException("Extra must be at least 1");
        }

        if(quantity + extra > 50) {
            throw new IllegalArgumentException("Maximum quantity is 50");
        }

        quantity += extra;
    }
}
