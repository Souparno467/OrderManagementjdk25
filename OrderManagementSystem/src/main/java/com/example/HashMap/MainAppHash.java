import com.example.HashMap.Item;
import com.example.HashMap.Order;

void main() {
    try {
        Order order = new Order();


        order.addItem(new Item(201, "Roadster Men Solid Round Neck T-shirt", 399));
        order.addItem(new Item(202, "WildHorn Genuine Leather Wallet", 1099));
        order.addItem(new Item(203, "Peter England Men Slim Fit Shirt", 1299));
        order.addItem(new Item(204, "Samsung Galaxy S23 FE 5G (128 GB)", 49999));
        order.addItem(new Item(205, "Oracle Java Programming Book by Herbert Schildt", 799));

        IO.println("---- All Items ----");
        order.viewItems();

        IO.println("---- Search Item ----");
        IO.println(order.searchItem("Peter England Men Slim Fit Shirt"));

        IO.println("---- Update Item ID 202 ----");
        order.updateItem(202, "WildHorn RFID Protected Wallet", 1199);
        order.viewItems();

        IO.println("---- Delete Item ID 204 ----");
        order.deleteItem(204);
        order.viewItems();

        IO.println("---- Sort Items by Name ----");
        for (Item item : order.getSortedItemsByName()) {
            IO.println(item);
        }

        IO.println("---- Sort Items by Price ----");
        for (Item item : order.getSortedItemsByPrice()) {
            IO.println(item);
        }
    } catch (Exception e) {
        IO.println("Error: " + e.getMessage());
    }
}
