package hw3.isp;

public class BasicPrinter implements IPrint, IScan {
    public void print(String content) { System.out.println("Printing: " + content); }
    public void scan(String content) { System.out.println("Scanning: " + content); }
}