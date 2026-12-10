// Abstract parent class containing common employee details.
public abstract class Employee implements Payable {

    // Private variables demonstrate encapsulation.
    private int id;
    private String name;
    private String department;

    // Constructor initializes common employee details.
    public Employee(int id, String name, String department) {
        if (id <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty.");
        }
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }

        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Getter methods allow safe access to private variables.
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    // Educational example: deduct a flat 10% from gross pay.
    // This is not a real statutory tax calculation.
    public double getNetPay() {
        return calculatePay() * 0.90;
    }
}
