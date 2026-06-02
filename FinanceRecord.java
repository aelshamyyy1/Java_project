package companysystem;

public class FinanceRecord {
    private Employee employee;
    private double amount;
    private String date;

    public FinanceRecord(Employee employee, String date) {
        this.employee = employee;
        this.amount = employee.calculateSalary();
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public Employee getEmployee() {
        return employee;
    }
}
