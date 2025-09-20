package hw3.srp;

public class SrpMain {
    public static void main(String[] args) {
        Order order = new Order("Laptop", 1, 1000);

        // Считаем стоимость
        OrderCalculator calculator = new OrderCalculator();
        double total = calculator.calculateTotal(order);
        System.out.println("Total: " + total);

        // Обрабатываем платеж
        PaymentProcessor payment = new PaymentProcessor();
        payment.processPayment("Credit Card");

        // Отправляем уведомление
        NotificationSender notify = new NotificationSender();
        notify.sendConfirmationEmail("user@example.com");
    }
}