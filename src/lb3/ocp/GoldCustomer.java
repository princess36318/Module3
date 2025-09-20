package lb3.ocp;

public class GoldCustomer implements Customer {
    @Override
    public double applyDiscount(double amount) {
        return amount * 0.8; // 20% скидка
    }
}
