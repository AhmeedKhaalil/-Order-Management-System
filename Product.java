package shopease;

public abstract class Product {
    private String id;
    private String name;
    private double basePrice;

    public Product(String id, String name, Double basePrice) {

        if(id == null || id.isEmpty())
            throw new IllegalArgumentException("Invalid product ID");

        if(name == null || name.isEmpty())
            throw new IllegalArgumentException("Invalid product name");

        if(basePrice == null || basePrice < 0)
            throw new IllegalArgumentException("Invalid product basePrice");

        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }
    protected void validateQuantity(int quantity) {
        if(quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
    }
    public abstract double calculateItemTotal(int quantity);
    public abstract String getPricingNote();
}
