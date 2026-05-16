// Scenario:
// The `OrderHelper` class accesses and modifies internal fields of the `Order` class directly.
// This makes `OrderHelper` too familiar with the internals of `Order`, violating encapsulation.
//
// Task for Students:
// Refactor the code to reduce coupling by using public methods in `Order` instead of accessing fields directly.
// Apply **Encapsulate Field**, **Move Method**, or **Hide Delegate** as needed.

// public class Order {
//     public List<Item> items = new ArrayList<>();
//     public double discount = 0.0;
// 
//     public void addItem(Item item) {
//         items.add(item);
//     }
// }
// 
// public class OrderHelper {
//     public void applyDiscount(Order order, double rate) {
//         double total = 0;
//         for (Item item : order.items) {
//             total += item.getPrice();
//         }
//         order.discount = total * rate;
//     }
// }

import java.util.List;
import java.util.ArrayList;

public class Order {
    private List<Item> items = new ArrayList<>();
    private double discount = 0.0;

    public void addItem(Item item) {
        items.add(item);
    }
    
    public void applyDiscount(double rate) {
        double total = 0;
        for (Item item : items) {
            total += item.getPrice();
        }
        this.discount = total * rate;
    }
}

class OrderHelper {
    public void applyDiscount(Order order, double rate) {
        order.applyDiscount(rate);
    }
}
