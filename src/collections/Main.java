
package collections;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create objects
        ArrayListDemo arrayList = new ArrayListDemo();
        HashMapDemo hashMap = new HashMapDemo();
        QueueDemo queue = new QueueDemo();

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println("     JAVA COLLECTIONS CHALLENGE");
            System.out.println("================================");
            System.out.println("1. ArrayList Operations");
            System.out.println("2. HashMap Operations");
            System.out.println("3. Queue Operations");
            System.out.println("4. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    arrayListMenu(sc, arrayList);
                    break;

                case 2:
                    hashMapMenu(sc, hashMap);
                    break;

                case 3:
                    queueMenu(sc, queue);
                    break;

                case 4:
                    System.out.println("Thank you for using Java Collections Challenge!");
                    break;

                default:
                    System.out.println("Invalid choice! Select 1 to 4.");
            }

        } while (choice != 4);

        sc.close();
    }

    // ArrayList menu
    public static void arrayListMenu(Scanner sc, ArrayListDemo list) {

        System.out.println("\n1. Add Item");
        System.out.println("2. Remove Item");
        System.out.println("3. Update Item");
        System.out.println("4. Search Item");
        System.out.println("5. Display Items");

        System.out.print("Enter choice: ");
        int choice = readInteger(sc);

        switch (choice) {

            case 1:
                System.out.print("Enter item: ");
                list.addItem(sc.nextLine());
                break;

            case 2:
                System.out.print("Enter item to remove: ");
                list.removeItem(sc.nextLine());
                break;

            case 3:
                System.out.print("Enter old item: ");
                String oldItem = sc.nextLine();

                System.out.print("Enter new item: ");
                String newItem = sc.nextLine();

                list.updateItem(oldItem, newItem);
                break;

            case 4:
                System.out.print("Enter item to search: ");
                list.searchItem(sc.nextLine());
                break;

            case 5:
                list.displayItems();
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // HashMap menu
    public static void hashMapMenu(Scanner sc, HashMapDemo map) {

        System.out.println("\n1. Add Student");
        System.out.println("2. Search Student");
        System.out.println("3. Update Student");
        System.out.println("4. Check Student ID");
        System.out.println("5. Display Students");

        System.out.print("Enter choice: ");
        int choice = readInteger(sc);

        switch (choice) {

            case 1:
                System.out.print("Enter Student ID: ");
                int id = readInteger(sc);

                System.out.print("Enter Student Name: ");
                map.addStudent(id, sc.nextLine());
                break;

            case 2:
                System.out.print("Enter Student ID: ");
                map.searchStudent(readInteger(sc));
                break;

            case 3:
                System.out.print("Enter Student ID: ");
                int updateId = readInteger(sc);

                System.out.print("Enter New Name: ");
                map.updateStudent(updateId, sc.nextLine());
                break;

            case 4:
                System.out.print("Enter Student ID: ");
                map.checkStudent(readInteger(sc));
                break;

            case 5:
                map.displayStudents();
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // Queue menu
    public static void queueMenu(Scanner sc, QueueDemo queue) {

        System.out.println("\n1. Add Item");
        System.out.println("2. Remove Item");
        System.out.println("3. Peek Front Item");
        System.out.println("4. Display Queue");

        System.out.print("Enter choice: ");
        int choice = readInteger(sc);

        switch (choice) {

            case 1:
                System.out.print("Enter item: ");
                queue.addItem(sc.nextLine());
                break;

            case 2:
                queue.removeItem();
                break;

            case 3:
                queue.peekItem();
                break;

            case 4:
                queue.displayQueue();
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // Safely read integer input
    public static int readInteger(Scanner sc) {

        while (true) {

            try {
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Enter a number: ");
            }
        }
    }
}
