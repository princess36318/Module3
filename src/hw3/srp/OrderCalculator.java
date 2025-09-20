package hw3.srp;

public class OrderCalculator {
    public double calculateTotal(Order order) {
        return order.getQuantity() * order.getPrice() * 0.9; // скидка 10%
    }
}