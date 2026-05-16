import java.util.List;
import java.util.ArrayList;
public class Order {
    private String id;
    private List<Item> items = new ArrayList<>();
    public Order(String id, List<Item> items) { this.id = id; this.items = items; }
    public Order() {}
    public String getId() { return id; }
    public List<Item> getItems() { return items; }
    public void addItem(Item i) { items.add(i); }
    public void processOrder() {}
}
