package companysystem;

public class FullTimeEmployee extends Employee {
    private double salary;
    private double bonus;

    public FullTimeEmployee(int id, String name, String email, Department department, Role role,
                            String type, double salary, double bonus) {
        super(id, name, email, department, role, type);
        this.salary = salary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return salary + bonus;
    }

    public double getSalary() { return salary; }
}
