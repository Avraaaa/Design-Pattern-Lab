// Scenario:
// This class uses comments to explain complex logic instead of writing self-explanatory code. 
// Overreliance on comments may indicate unclear code structure or poor naming. When code is changed, 
// comments may become outdated and misleading.
//
// Task for Students:
// Refactor the code by replacing comments with clearer method names and logic. Use Extract Method and Rename Method 
// to make the code more self-documenting so that the comments become unnecessary.

// public class OrderProcessor {
// 
//     public void processOrder(Order order) {
//         // Check if order has items
//         if (order.getItems().size() == 0) {
//             System.out.println("Order is empty");
//             return;
//         }
// 
//         // Calculate total price
//         double total = 0;
//         for (Item item : order.getItems()) {
//             total += item.getPrice();
//         }
// 
//         // Apply tax
//         double tax = total * 0.2;
// 
//         // Print total
//         System.out.println("Total with tax: " + (total + tax));
//     }
// }
public class OrderProcessor {

    public void processOrder(Order order) {
        if (isOrderEmpty(order)) {
            printEmptyOrderMessage();
            return;
        }

        double totalWithTax = calculateTotalWithTax(order);
        printTotal(totalWithTax);
    }
    
    private boolean isOrderEmpty(Order order) {
        return order.getItems().size() == 0;
    }
    
    private void printEmptyOrderMessage() {
        System.out.println("Order is empty");
    }
    
    private double calculateTotalWithTax(Order order) {
        double total = 0;
        for (Item item : order.getItems()) {
            total += item.getPrice();
        }
        return total + (total * 0.2);
    }
    
    private void printTotal(double total) {
        System.out.println("Total with tax: " + total);
    }
}
