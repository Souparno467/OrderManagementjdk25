package com.example.WithoutHashMap;

public class Order implements OrderOperations {
    private final java.util.Set<Item> items = new java.util.HashSet<>();

    @Override
    public void addItem(Item item) throws DuplicateItemException {
        if (!items.add(item)) {
            throw new DuplicateItemException("com.example.WithoutHashMap.Item with ID " + item.getItemId() + " already exists!");
        }
    }

    @Override
    public void viewItems() {
        if (items.isEmpty()) {
            IO.println("No items in the order.");
        } else {
            for (Item i : items) {
                IO.println(i);
            }
        }
    }

    @Override
    public void updateItem(int itemId, String newName, double newPrice) throws ItemNotFoundException {
        Item found = null;
        for (Item i : items) {
            if (i.getItemId() == itemId) {
                found = i;
                break;
            }
        }
        if (found == null) {
            throw new ItemNotFoundException("com.example.WithoutHashMap.Item not found with ID: " + itemId);
        }
        found.setItemName(newName);
        found.setPrice(newPrice);
    }

    @Override
    public void deleteItem(int itemId) throws ItemNotFoundException {
        Item toRemove = null;
        for (Item i : items) {
            if (i.getItemId() == itemId) {
                toRemove = i;
                break;
            }
        }
        if (toRemove == null) {
            throw new ItemNotFoundException("com.example.WithoutHashMap.Item not found with ID: " + itemId);
        }
        items.remove(toRemove);
    }

    @Override
    public Item searchItem(String name) throws ItemNotFoundException {
        for (Item i : items) {
            if (i.getItemName().equalsIgnoreCase(name)) return i;
        }
        throw new ItemNotFoundException("com.example.WithoutHashMap.Item with name " + name + " not found!");
    }

    @Override
    public java.util.Set<Item> getAllItems() {
        return items; // callers make a defensive copy when needed
    }
}
