import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        System.out.println();
        System.out.println("  ============================================");
        System.out.println("    Student Record Management System v1.0");
        System.out.println("    ElevateLabs Java Developer Internship");
        System.out.println("  ============================================");

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("  -------- MAIN MENU --------");
            System.out.println("  1. Add Student");
            System.out.println("  2. View All Students");
            System.out.println("  3. Update Student");
            System.out.println("  4. Delete Student");
            System.out.println("  5. Exit");
            System.out.println("  ---------------------------");
            System.out.print("  Enter your choice (1-5): ");

            if (!scanner.hasNextInt()) {
                System.out.println("  Please enter a number between 1 and 5.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\n  -- Add New Student --");
                    System.out.print("  Student ID   : ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("  ID must be a number.");
                        scanner.nextLine();
                        break;
                    }
                    int addId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("  Name         : ");
                    String addName = scanner.nextLine().trim();

                    System.out.print("  Marks (0-100): ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("  Marks must be a number.");
                        scanner.nextLine();
                        break;
                    }
                    double addMarks = scanner.nextDouble();
                    scanner.nextLine();

                    manager.addStudent(addId, addName, addMarks);
                    break;

                case 2:
                    System.out.println("\n  -- All Student Records --");
                    manager.viewAllStudents();
                    break;

                case 3:
                    System.out.println("\n  -- Update Student --");
                    System.out.print("  Enter Student ID to update: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("  ID must be a number.");
                        scanner.nextLine();
                        break;
                    }
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("  New Name         : ");
                    String updateName = scanner.nextLine().trim();

                    System.out.print("  New Marks (0-100): ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("  Marks must be a number.");
                        scanner.nextLine();
                        break;
                    }
                    double updateMarks = scanner.nextDouble();
                    scanner.nextLine();

                    manager.updateStudent(updateId, updateName, updateMarks);
                    break;

                case 4:
                    System.out.println("\n  -- Delete Student --");
                    System.out.print("  Enter Student ID to delete: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("  ID must be a number.");
                        scanner.nextLine();
                        break;
                    }
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    manager.deleteStudent(deleteId);
                    break;

                case 5:
                    System.out.println("\n  Exiting... Goodbye!");
                    System.out.println("  ============================================");
                    running = false;
                    break;

                default:
                    System.out.println("  Invalid choice. Please enter 1 to 5.");
            }
        }

        scanner.close();
    }
}
