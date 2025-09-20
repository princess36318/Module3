package pr3;

public class PercentageDiscount implements Discount {
    private final double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double apply(double totalAmount) {
        return totalAmount * (1 - percent / 100.0);
    }
}
