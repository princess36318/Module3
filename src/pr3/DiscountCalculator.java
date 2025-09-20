package pr3;

public class DiscountCalculator {
    private Discount discount;

    public DiscountCalculator(Discount discount) {
        this.discount = discount;
    }

    public double calculate(double amount) {
        return discount.apply(amount);
    }
}
