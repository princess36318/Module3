package hw3.isp;

public class IspMain {
    public static void main(String[] args) {
        AllInOnePrinter allInOne = new AllInOnePrinter();
        BasicPrinter basic = new BasicPrinter();

        System.out.println("=== AllInOnePrinter ===");
        allInOne.print("Document 1");
        allInOne.scan("Document 1");
        allInOne.fax("Document 1");

        System.out.println("\n=== BasicPrinter ===");
        basic.print("Document 2");
        basic.scan("Document 2");
    }
}