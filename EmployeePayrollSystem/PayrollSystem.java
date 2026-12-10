import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

// Stores employees and prepares the payroll report.
public class PayrollSystem {

    private ArrayList<Employee> employees = new ArrayList<>();

    // Add an employee to the list.
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }

        // Prevent duplicate employee IDs.
        for (Employee existing : employees) {
            if (existing.getId() == employee.getId()) {
                throw new IllegalArgumentException("Employee ID already exists.");
            }
        }

        employees.add(employee);
    }

    // Display employees sorted by net pay, highest first.
    public void displayReport() {
        if (employees.isEmpty()) {
            System.out.println("No employees are available.");
            return;
        }

        ArrayList<Employee> sortedEmployees = new ArrayList<>(employees);

        Collections.sort(sortedEmployees,
                Comparator.comparingDouble(Employee::getNetPay).reversed());

        System.out.println("\\n========== EMPLOYEE PAYROLL REPORT ==========");

        for (Employee employee : sortedEmployees) {
            System.out.println("---------------------------------------------");
            System.out.println("ID         : " + employee.getId());
            System.out.println("Name       : " + employee.getName());
            System.out.println("Department : " + employee.getDepartment());
            System.out.printf("Gross Pay  : %.2f%n", employee.calculatePay());
            System.out.printf("Net Pay    : %.2f%n", employee.getNetPay());
        }

        // Calculate total net pay for each department.
        HashMap<String, Double> departmentTotals = new HashMap<>();

        for (Employee employee : employees) {
            String department = employee.getDepartment();
            double currentTotal = departmentTotals.getOrDefault(department, 0.0);
            departmentTotals.put(department, currentTotal + employee.getNetPay());
        }

        System.out.println("\\n========== DEPARTMENT-WISE NET PAY ==========");
        for (Map.Entry<String, Double> entry : departmentTotals.entrySet()) {
            System.out.printf("%s : %.2f%n", entry.getKey(), entry.getValue());
        }
    }
}
