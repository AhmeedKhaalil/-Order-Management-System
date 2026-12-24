package shopease;

public class CardPayment implements PaymentMethod {
    private String cardNumber;
    private String cardHolderName;
    private double availableLimit;

    public CardPayment(String cardNumber, String cardHolderName, double availableLimit) {

        if (cardHolderName == null || cardHolderName.isBlank()) {
            throw new IllegalArgumentException("Invalid card holder name");
        }

        if (cardNumber == null || !cardNumber.matches("[0-9]{16}")) {
            throw new IllegalArgumentException("Card number must be exactly 16 digits");
        }

        if (availableLimit <= 0) {
            throw new IllegalArgumentException("Available limit must be greater than 0");
        }
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.availableLimit = availableLimit;
    }
    @Override
    public String getName() {
            return "Card ending " + cardNumber.substring(12);
    }
    @Override
    public double calculateFee(double orderTotal) {
        return(orderTotal*2)/100;
    }
    @Override
    public boolean pay(double amount) {
        if (amount <= availableLimit) {
            availableLimit -= amount;
            return true;
        }
        return false;
    }

}
