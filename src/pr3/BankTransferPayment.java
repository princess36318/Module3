package pr3;

public class BankTransferPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Оплата банковским переводом на сумму " + amount);
    }
}
