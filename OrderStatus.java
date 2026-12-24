package shopease;

public enum OrderStatus {
    PENDING("Waiting for payment"),
    PAID("Paid, waiting to be shipped"),
    SHIPPED("On the way to the customer"),
    DELIVERED("Delivered to the customer"),
    CANCELED("Cancelled");
    private String label;
    OrderStatus(String label){
        this.label = label;
    }
    public String getLabel() {
        return label;
    }
    public boolean canMoveTo(OrderStatus next) {

        if (this == PENDING) {
            return next == PAID || next == CANCELED;
        }

        if (this == PAID) {
            return next == SHIPPED || next == CANCELED;
        }

        if (this == SHIPPED) {
            return next == DELIVERED;
        }

        return false;
    }

}
