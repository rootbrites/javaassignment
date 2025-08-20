import java.util.Scanner;

public class StudentManager {
    private static String[] students;  // Array to store student names
    private static int count = 0;      // Number of students added

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize array size
        System.out.print("Enter maximum number of students: ");
        int size = sc.nextInt();
        sc.nextLine(); // consume newline
        students = new String[size];

        int choice;
        do {
            // Menu
            System.out.println("\n--- Student Manager ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent(sc);
                case 2 -> displayStudents();
                case 3 -> searchStudent(sc);
                case 4 -> removeStudent(sc);
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }

    // Add student
    private static void addStudent(Scanner sc) {
        if (count == students.length) {
            System.out.println("List is full. Cannot add more students.");
            return;
        }
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        students[count++] = name;
        System.out.println("Student added: " + name);
    }

    // Display students
    private static void displayStudents() {
        if (count == 0) {
            System.out.println("No students to display.");
            return;
        }
        System.out.println("\nList of Students:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + students[i]);
        }
    }

    // Search student
    private static void searchStudent(Scanner sc) {
        System.out.print("Enter name to search: ");
        String name = sc.nextLine();
        for (int i = 0; i < count; i++) {
            if (students[i].equalsIgnoreCase(name)) {
                System.out.println(name + " found at position " + (i + 1));
                return;
            }
        }
        System.out.println(name + " not found.");
    }

    // Remove student
    private static void removeStudent(Scanner sc) {
        System.out.print("Enter name to remove: ");
        String name = sc.nextLine();
        for (int i = 0; i < count; i++) {
            if (students[i].equalsIgnoreCase(name)) {
                // Shift elements left
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[--count] = null;
                System.out.println(name + " removed from the list.");
                return;
            }
        }
        System.out.println(name + " not found.");
    }
}
