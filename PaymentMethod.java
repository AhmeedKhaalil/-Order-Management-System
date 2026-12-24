package shopease;

public interface PaymentMethod {
    public String getName();
    public double calculateFee(double orderTotal);
    public boolean pay(double amount);

}
