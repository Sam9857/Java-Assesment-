import java.util.Scanner;

// Main class: program execution starts from main().
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PayrollSystem payroll = new PayrollSystem();

        // Add sample employees so the report can be demonstrated immediately.
        try {
            payroll.addEmployee(
                    new FullTimeEmployee(101, "Rahul", "IT", 50000));

            payroll.addEmployee(
                    new PartTimeEmployee(102, "Amit", "HR", 300, 80));

            payroll.addEmployee(
                    new Contractor(103, "Priya", "IT", 40000));

            payroll.addEmployee(
                    new Manager(104, "Sneha", "Finance", 60000, 10000));

        } catch (IllegalArgumentException e) {
            System.out.println("Could not add sample employee: " + e.getMessage());
        }

        int choice = 0;

        // Keep showing the menu until the user chooses Exit.
        while (choice != 2) {
            System.out.println("\\n===== EMPLOYEE PAYROLL SYSTEM =====");
            System.out.println("1. Display Payroll Report");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        payroll.displayReport();
                        break;

                    case 2:
                        System.out.println("Thank you for using the system!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please enter 1 or 2.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        scanner.close();
    }
}
