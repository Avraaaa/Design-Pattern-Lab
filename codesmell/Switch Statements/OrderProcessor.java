// Scenario:
// The code is using a `switch` statement to handle the processing of different order types. 
// However, as new order types are added, you will need to modify the `switch` statement in many places 
// throughout the code, which leads to code duplication and introduces the risk of inconsistent logic in 
// different parts of the system. This becomes difficult to maintain and scale over time.
//
// Task for Students:
// Refactor the code to remove the `switch` statement by using polymorphism. Each `OrderType` should be a 
// subclass or have its own class with a specific `processOrder()` method. 
// Apply the **Replace Conditional with Polymorphism** refactoring technique.

// public class OrderProcessor {
//     public void processOrder(String orderType) {
//         switch (orderType) {
//             case "Online":
//                 processOnlineOrder();
//                 break;
//             case "Offline":
//                 processOfflineOrder();
//                 break;
//             case "Special":
//                 processSpecialOrder();
//                 break;
//             default:
//                 System.out.println("Unknown order type");
//                 break;
//         }
//     }
// 
//     private void processOnlineOrder() {
//         System.out.println("Processing online order");
//     }
// 
//     private void processOfflineOrder() {
//         System.out.println("Processing offline order");
//     }
// 
//     private void processSpecialOrder() {
//         System.out.println("Processing special order");
//     }
// }

import java.util.List;
import java.util.ArrayList;

class Order {
    private String id;
    private List<Item> items = new ArrayList<>();
    public Order(String id, List<Item> items) { this.id = id; this.items = items; }
    public Order() {}
    public String getId() { return id; }
    public List<Item> getItems() { return items; }
    public void addItem(Item i) { items.add(i); }
    public void processOrder() {}
}

class OnlineOrder extends Order {
    @Override
    public void processOrder() {
        System.out.println("Processing online order");
    }
}

class OfflineOrder extends Order {
    @Override
    public void processOrder() {
        System.out.println("Processing offline order");
    }
}

class SpecialOrder extends Order {
    @Override
    public void processOrder() {
        System.out.println("Processing special order");
    }
}

public class OrderProcessor {
    public void processOrder(Order order) {
        if (order != null) {
            order.processOrder();
        } else {
            System.out.println("Unknown order type");
        }
    }
}
