package lb3.ocp;

public class SilverCustomer implements Customer {
    @Override
    public double applyDiscount(double amount) {
        return amount * 0.9; // 10% скидка
    }
}