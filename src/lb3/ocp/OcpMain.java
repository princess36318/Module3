package lb3.ocp;

public class OcpMain {
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();

        Customer regular = new RegularCustomer();
        Customer silver = new SilverCustomer();
        Customer gold = new GoldCustomer();

        double amount = 1000;

        System.out.println("Regular: " + calculator.calculate(regular, amount));
        System.out.println("Silver: " + calculator.calculate(silver, amount));
        System.out.println("Gold: " + calculator.calculate(gold, amount));
    }
}