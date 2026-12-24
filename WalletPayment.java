package shopease;

public class WalletPayment implements PaymentMethod{
    private String phoneNumber;
    private double balance;
    public WalletPayment(String phoneNumber, double balance) {

        if (phoneNumber == null || !phoneNumber.matches("01[0-9]{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }


    @Override
    public String getName() {
        return "Wallet"+phoneNumber;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0.00;
    }

    @Override
    public boolean pay(double amount) {
        if(balance>=amount) {
            balance-=amount;
            return true;
        }
        return false;
    }
}
