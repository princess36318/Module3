package lb3.srp;

public class SrpMain {
    public static void main(String[] args) {
        // Создаём счет
        Invoice invoice = new Invoice();
        invoice.addItem(new Item("Laptop", 1000, 1));
        invoice.addItem(new Item("Mouse", 50, 2));

        // Считаем общую сумму
        InvoiceCalculator calculator = new InvoiceCalculator();
        double total = calculator.calculateTotal(invoice);
        System.out.println("Total: " + total);

        // Сохраняем счёт
        InvoiceRepository repository = new InvoiceRepository();
        repository.save(invoice);
    }
}
