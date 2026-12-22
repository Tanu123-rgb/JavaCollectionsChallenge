
package collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    // Create a HashMap
    private HashMap<Integer, String> students = new HashMap<>();

    // Insert student details
    public void addStudent(int id, String name) {

        students.put(id, name);
        System.out.println("Student added successfully!");
    }

    // Retrieve student name
    public void searchStudent(int id) {

        if (students.containsKey(id)) {
            System.out.println("Student Name: " + students.get(id));
        } else {
            System.out.println("Student not found!");
        }
    }

    // Update student name
    public void updateStudent(int id, String newName) {

        if (students.containsKey(id)) {
            students.put(id, newName);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Check whether student ID exists
    public void checkStudent(int id) {

        if (students.containsKey(id)) {
            System.out.println("Student ID exists!");
        } else {
            System.out.println("Student ID does not exist!");
        }
    }

    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {

            System.out.println(
                "ID: " + entry.getKey() +
                " | Name: " + entry.getValue()
            );
        }
    }
}
