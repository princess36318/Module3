package lb3.srp;

import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public List<Item> getItems() {
        return items;
    }
}