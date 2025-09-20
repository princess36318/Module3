package lb3.srp;

public class InvoiceCalculator {
    public double calculateTotal(Invoice invoice) {
        return invoice.getItems().stream()
                .mapToDouble(Item::getTotalPrice)
                .sum();
    }
}