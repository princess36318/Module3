package lb3.ocp;

public class RegularCustomer implements Customer {
    @Override
    public double applyDiscount(double amount) {
        return amount; // без скидки
    }
}