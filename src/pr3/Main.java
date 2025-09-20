package pr3;

public class Main {
    public static void main(String[] args) {
        Order order = new Order(
                new CreditCardPayment(),
                new CourierDelivery(),
                new EmailNotification(),
                new DiscountCalculator(new PercentageDiscount(10)) // 10% скидка
        );

        order.addProduct(new Product("Телефон", 50000, 1));
        order.addProduct(new Product("Чехол", 2000, 2));

        order.processOrder();
    }
}

