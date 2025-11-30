import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static StudentManager manager = new StudentManager();
    
    public static void main(String[] args) {
        int choice = 0;

        while (choice != 5) {
            displayMenu();
            
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); 

                switch (choice) {
                    case 1:
                        enterStudentDetails();
                        break;
                    case 2:
                        enterMarks();
                        break;
                    case 3:
                        manager.displayStudentStatus();
                        break;
                    case 4:
                        displayStudentDetails();
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number for your choice.");
                scanner.nextLine(); 
                choice = 0;
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Enter Student Details");
        System.out.println("2. Enter Marks");
        System.out.println("3. Display Student Status");
        System.out.println("4. Display Student Details");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void enterStudentDetails() {
        System.out.println("\n--- Enter Student Details ---");
        System.out.print("Enter KKU ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter number of courses: ");
        int numCourses = scanner.nextInt();
        
        Student student = new GraduateStudent(id, name, numCourses);
        manager.addStudent(student);
        System.out.println("Student added successfully!");
    }

    private static void enterMarks() {
        System.out.println("\n--- Enter Marks ---");
    }

    private static void displayStudentDetails() {
        System.out.println("\n--- Display Student Details ---");
        System.out.print("Enter Student KKU ID: ");
        String id = scanner.nextLine();
        manager.displayStudentDetails(id);
    }
}
