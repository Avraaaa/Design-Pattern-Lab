// Scenario:
// The `InvoicePrinter` class accesses many details of the `Invoice` class (e.g., lineItems, totals) and performs logic
// that arguably belongs to `Invoice`. This violates encapsulation and creates tight coupling.
// 
// Task for Students:
// Refactor the code by moving relevant logic (like total and tax calculation) into the `Invoice` class.
// Apply the **Move Method** refactoring technique.

// public class InvoicePrinter {
//     public void printInvoice(Invoice invoice) {
//         double subtotal = 0;
//         for (LineItem item : invoice.getItems()) {
//             subtotal += item.getPrice();
//         }
//         double tax = subtotal * 0.2;
//         double total = subtotal + tax;
// 
//         System.out.println("Subtotal: " + subtotal);
//         System.out.println("Tax: " + tax);
//         System.out.println("Total: " + total);
//     }
// }
public class InvoicePrinter {
    public void printInvoice(Invoice invoice) {
        System.out.println("Subtotal: " + invoice.getSubtotal());
        System.out.println("Tax: " + invoice.getTax());
        System.out.println("Total: " + invoice.getTotal());
    }
}
