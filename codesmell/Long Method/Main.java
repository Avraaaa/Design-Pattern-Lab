import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Item item1 = new Item("Laptop", 1000.0);
        Item item2 = new Item("Mouse", 50.0);
        Order order = new Order("ORD123", Arrays.asList(item1, item2));

        InvoiceGenerator generator = new InvoiceGenerator();
        generator.generateInvoice(order);
    }
}
