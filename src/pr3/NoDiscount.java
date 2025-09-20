package pr3;

public class NoDiscount implements Discount {
    @Override
    public double apply(double totalAmount) {
        return totalAmount;
    }
}
