
package collections;

import java.util.ArrayList;

public class ArrayListDemo {

    // Create an ArrayList
    private ArrayList<String> items = new ArrayList<>();

    // Add an item
    public void addItem(String item) {
        items.add(item);
        System.out.println("Item added successfully!");
    }

    // Remove an item
    public void removeItem(String item) {

        if (items.remove(item)) {
            System.out.println("Item removed successfully!");
        } else {
            System.out.println("Item not found!");
        }
    }

    // Update an item
    public void updateItem(String oldItem, String newItem) {

        int index = items.indexOf(oldItem);

        if (index != -1) {
            items.set(index, newItem);
            System.out.println("Item updated successfully!");
        } else {
            System.out.println("Item not found!");
        }
    }

    // Search for an item
    public void searchItem(String item) {

        if (items.contains(item)) {
            System.out.println("Item found: " + item);
        } else {
            System.out.println("Item not found!");
        }
    }

    // Display all items
    public void displayItems() {

        if (items.isEmpty()) {
            System.out.println("List is empty!");
            return;
        }

        System.out.println("\n===== ARRAYLIST ITEMS =====");

        for (String item : items) {
            System.out.println(item);
        }
    }
}
