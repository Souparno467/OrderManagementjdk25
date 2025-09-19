import com.example.WithoutHashMap.Item;
import com.example.WithoutHashMap.Order;
import com.example.WithoutHashMap.SortByName;
import com.example.WithoutHashMap.SortByPrice;

void main() {
    try {
        var order = new Order();

        order.addItem(new Item(1001, "Apple iPhone 15 Pro (256 GB, Natural Titanium)", 134900));
        order.addItem(new Item(1002, "Samsung Galaxy S23 FE 5G (128 GB, Graphite)", 49999));
        order.addItem(new Item(1003, "ASUS Vivobook 15 (Intel Core i5 12th Gen)", 52990));
        order.addItem(new Item(1004, "boAt Airdopes 141 ANC TWS Earbuds", 1499));
        order.addItem(new Item(1005, "Allen Solly Men's Slim Fit Shirt", 1299));
        order.addItem(new Item(1006, "Nike Revolution 6 Running Shoes", 3499));
        order.addItem(new Item(1007, "Pigeon Amaze Plus Electric Kettle", 899));
        order.addItem(new Item(1008, "Whirlpool 7 kg Fully Automatic Washing Machine", 20990));
        order.addItem(new Item(1009, "Lakmé 9 to 5 Primer + Matte Lipstick", 499));
        order.addItem(new Item(1010, "Beardo Activated Charcoal Face Wash", 225));

        println("---- All Items ----");
        order.viewItems();

        println("\n---- Search com.example.WithoutHashMap.Item ----");
        println(order.searchItem("boAt Airdopes 141 ANC TWS Earbuds").toString());

        println("\n---- Update com.example.WithoutHashMap.Item (ID 1004) ----");
        order.updateItem(1004, "boAt Airdopes 161 TWS Earbuds", 1299);
        order.viewItems();

        println("\n---- Delete com.example.WithoutHashMap.Item (ID 1005) ----");
        order.deleteItem(1005);
        order.viewItems();

        println("\n---- Sort Items by Name ----");
        java.util.List<Item> byName = new java.util.ArrayList<>(order.getAllItems());
        java.util.Collections.sort(byName, new SortByName());
        for (Item i : byName) println(i.toString());

        println("\n---- Sort Items by Price ----");
        java.util.List<Item> byPrice = new java.util.ArrayList<>(order.getAllItems());
        java.util.Collections.sort(byPrice, new SortByPrice());
        for (Item i : byPrice) println(i.toString());

    } catch (Exception e) {
        println("Error: " + e.getMessage());
    }
}

static void print(String s) {
    try {
        System.out.write(s.getBytes());
    } catch (java.io.IOException ignored) {}
}

static void println(String s) {
    print(s + "\n");
}
