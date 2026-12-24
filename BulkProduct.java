package shopease;

public class BulkProduct extends Product{
    private int bulkThreshold;
    private double discountPercent;

    public BulkProduct(String id, String name, Double basePrice,int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
        if (discountPercent <= 0 || discountPercent > 50) {
            throw new IllegalArgumentException("Invalid discount percentage");
        }
        if (bulkThreshold < 2) {
            throw new IllegalArgumentException("Invalid bulk threshold");
        }
        this.discountPercent = discountPercent;
        this.bulkThreshold = bulkThreshold;
    }
    @Override
    public double calculateItemTotal(int quantity)
    {
        validateQuantity(quantity);
        double total = quantity * getBasePrice();
        if (quantity >= bulkThreshold) {
            return total- (getBasePrice()*quantity)*discountPercent/100;
        }

            return total;
    }
    @Override
    public String getPricingNote(){
        return discountPercent+ "off when buying" + bulkThreshold +"or more" ;
    }
    }
