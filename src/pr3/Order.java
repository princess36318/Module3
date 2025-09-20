package pr3;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products = new ArrayList<>();
    private IPayment payment;
    private IDelivery delivery;
    private INotification notification;
    private DiscountCalculator discountCalculator;

    public Order(IPayment payment, IDelivery delivery,
                 INotification notification, DiscountCalculator discountCalculator) {
        this.payment = payment;
        this.delivery = delivery;
        this.notification = notification;
        this.discountCalculator = discountCalculator;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double calculateTotal() {
        double sum = 0;
        for (Product product : products) {
            sum += product.getTotalPrice();
        }
        return discountCalculator.calculate(sum);
    }

    public void processOrder() {
        double finalAmount = calculateTotal();
        payment.processPayment(finalAmount);
        delivery.deliverOrder(this);
        notification.sendNotification("Ваш заказ на сумму " + finalAmount + " успешно обработан!");
    }
}
