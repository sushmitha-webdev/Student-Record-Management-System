
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

// 1. Create a Student class
class Student {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    // Setters (for updating)
    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }
}

public class StudentRecordManagementSystem {
    // 2. Use ArrayList to store student objects
    private static ArrayList<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1; // To auto-generate unique IDs

    public static void main(String[] args) {
        int choice;
        do {
            displayMenu();
            choice = getChoice();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting system!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println(); // Add a newline for better readability
        } while (choice != 5);

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("--- Student Record Management System ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getChoice() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Consume the invalid input
            return -1; // Return an invalid choice
        } finally {
             scanner.nextLine(); // Consume the remaining newline character
        }
    }

    // 3. Implement options: Add
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        double marks = -1;
        while (marks < 0 || marks > 100) {
            try {
                System.out.print("Enter student marks (0-100): ");
                marks = scanner.nextDouble();
                if (marks < 0 || marks > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number for marks.");
                scanner.next(); // Consume the invalid input
            } finally {
                 scanner.nextLine(); // Consume the remaining newline character
            }
        }
        
        Student newStudent = new Student(nextId++, name, marks);
        studentList.add(newStudent);
        System.out.println("Student added successfully! ID: " + newStudent.getId());
    }

    // 3. Implement options: View
    private static void viewStudents() {
        System.out.println("\n--- All Students ---");
        if (studentList.isEmpty()) {
            System.out.println("No students in the record.");
            return;
        }
        for (Student student : studentList) {
            System.out.println(student);
        }
    }

    // Helper method to find a student by ID
    private static Student findStudentById(int id) {
        for (Student student : studentList) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null; // Student not found
    }

    // 3. Implement options: Update
    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        if (studentList.isEmpty()) {
            System.out.println("No students to update.");
            return;
        }

        System.out.print("Enter the ID of the student to update: ");
        int idToUpdate = -1;
        try {
            idToUpdate = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number for ID.");
            scanner.next(); // Consume the invalid input
            scanner.nextLine(); // Consume remaining newline
            return;
        }
        scanner.nextLine(); // Consume the remaining newline character

        Student studentToUpdate = findStudentById(idToUpdate);

        if (studentToUpdate == null) {
            System.out.println("Student with ID " + idToUpdate + " not found.");
            return;
        }

        System.out.println("Current Student Details: " + studentToUpdate);
        System.out.print("Enter new name (leave blank to keep current: '" + studentToUpdate.getName() + "'): ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            studentToUpdate.setName(newName);
        }

        double newMarks = -1;
        System.out.print("Enter new marks (0-100) (enter -1 to keep current: " + studentToUpdate.getMarks() + "): ");
        try {
            newMarks = scanner.nextDouble();
            if (newMarks != -1) {
                while (newMarks < 0 || newMarks > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                    System.out.print("Enter new marks (0-100): ");
                    newMarks = scanner.nextDouble();
                }
                studentToUpdate.setMarks(newMarks);
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Marks not updated.");
            scanner.next(); // Consume the invalid input
        } finally {
            scanner.nextLine(); // Consume the remaining newline character
        }

        System.out.println("Student updated successfully!");
        System.out.println("New Details: " + studentToUpdate);
    }

    // 3. Implement options: Delete
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        if (studentList.isEmpty()) {
            System.out.println("No students to delete.");
            return;
        }

        System.out.print("Enter the ID of the student to delete: ");
        int idToDelete = -1;
         try {
            idToDelete = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number for ID.");
            scanner.next(); // Consume the invalid input
            scanner.nextLine(); // Consume remaining newline
            return;
        }
        scanner.nextLine(); // Consume the remaining newline character

        Student studentToDelete = null;
        int indexToRemove = -1;
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == idToDelete) {
                studentToDelete = studentList.get(i);
                indexToRemove = i;
                break;
            }
        }

        if (studentToDelete == null) {
            System.out.println("Student with ID " + idToDelete + " not found.");
        } else {
            studentList.remove(indexToRemove);
            System.out.println("Student " + studentToDelete.getName() + " (ID: " + idToDelete + ") deleted successfully!");
        }
    }
}