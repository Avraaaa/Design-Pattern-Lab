// Scenario:
// The `AuditLogger` class was introduced to encapsulate logging logic, but it only contains one trivial method. 
// Maintaining such a class adds unnecessary complexity and overhead without delivering meaningful value.
//
// Task for Students:
// Refactor the code by inlining the class or moving the method to a more appropriate existing class.
// Apply the **Inline Class** refactoring technique.

// public class AuditLogger {
// 
//     public void log(String message) {
//         System.out.println("Audit Log: " + message);
//     }
// }
//
// public class OrderService {
//     private AuditLogger logger = new AuditLogger();
//
//     public void placeOrder(String orderId) {
//         logger.log("Order placed: " + orderId);
//     }
// }

public class AuditLogger {
    // Empty class should other classes require it.
}

class OrderService {
    public void placeOrder(String orderId) {
        System.out.println("Audit Log: Order placed: " + orderId);
    }
}
