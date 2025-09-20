package lb3.srp;

public class InvoiceRepository {
    public void save(Invoice invoice) {
        System.out.println("Saving invoice:");
        invoice.getItems().forEach(System.out::println);
    }
}