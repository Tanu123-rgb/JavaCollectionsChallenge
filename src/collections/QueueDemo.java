
package collections;

import java.util.Queue;
import java.util.LinkedList;

public class QueueDemo {

    // Create a Queue
    private Queue<String> queue = new LinkedList<>();

    // Add item to queue
    public void addItem(String item) {

        queue.add(item);
        System.out.println("Item added to queue successfully!");
    }

    // Remove item from queue
    public void removeItem() {

        if (!queue.isEmpty()) {
            String removedItem = queue.remove();
            System.out.println("Removed item: " + removedItem);
        } else {
            System.out.println("Queue is empty!");
        }
    }

    // View front item
    public void peekItem() {

        if (!queue.isEmpty()) {
            System.out.println("Front item: " + queue.peek());
        } else {
            System.out.println("Queue is empty!");
        }
    }

    // Display all queue items
    public void displayQueue() {

        if (queue.isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("\n===== QUEUE ITEMS =====");

        for (String item : queue) {
            System.out.println(item);
        }
    }
}
