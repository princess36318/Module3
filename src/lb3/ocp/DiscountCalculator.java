package lb3.ocp;

public class DiscountCalculator {
    public double calculate(Customer customer, double amount) {
        return customer.applyDiscount(amount);
    }
}