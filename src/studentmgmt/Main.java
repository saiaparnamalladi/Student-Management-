package studentmgmt;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search by ID");
            System.out.println("6. Search by Name");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();
                    manager.addStudent(new Student(id, name, age, grade));
                    System.out.println("Student added.");
                }
                case 2 -> manager.displayAll();
                case 3 -> {
                    System.out.print("Enter ID to update: ");
                    String id = sc.nextLine();
                    Student s = manager.searchById(id);
                    if (s != null) {
                        System.out.print("New Name: ");
                        String name = sc.nextLine();
                        System.out.print("New Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Grade: ");
                        String grade = sc.nextLine();
                        manager.updateStudent(id, name, age, grade);
                        System.out.println("Student updated.");
                    } else {
                        System.out.println("Student not found.");
                    }
                }
                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    String id = sc.nextLine();
                    manager.deleteStudent(id);
                    System.out.println("Student deleted if found.");
                }
                case 5 -> {
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    Student s = manager.searchById(id);
                    if (s != null) {
                        System.out.println(s.display());
                    } else {
                        System.out.println("Student not found.");
                    }
                }
                case 6 -> {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    List<Student> found = manager.searchByName(name);
                    if (found.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : found) {
                            System.out.println(s.display());
                        }
                    }
                }
                case 0 -> {
                    manager.saveToFile();
                    System.out.println("Data saved. Exiting...");
                }
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}
