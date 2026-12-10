// Managers receive a basic salary plus a bonus.
public class Manager extends Employee {

    private double basicSalary;
    private double bonus;

    public Manager(int id, String name, String department,
                   double basicSalary, double bonus) {
        super(id, name, department);

        if (basicSalary < 0 || bonus < 0) {
            throw new IllegalArgumentException("Salary and bonus cannot be negative.");
        }
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculatePay() {
        return basicSalary + bonus;
    }
}
