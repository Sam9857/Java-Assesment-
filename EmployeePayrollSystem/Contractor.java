// Contractors receive a fee for their project.
public class Contractor extends Employee {

    private double projectFee;

    public Contractor(int id, String name, String department,
                      double projectFee) {
        super(id, name, department);

        if (projectFee < 0) {
            throw new IllegalArgumentException("Project fee cannot be negative.");
        }
        this.projectFee = projectFee;
    }

    @Override
    public double calculatePay() {
        return projectFee;
    }
}
