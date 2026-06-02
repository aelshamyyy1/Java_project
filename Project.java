package companysystem;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private int id;
    private String name;
    private double income;
    private List<Employee> employees = new ArrayList<>();

    public Project(int id, String name, double income) {
        this.id = id;
        this.name = name;
        this.income = income;
    }

    public void assignEmployee(Employee e) {
        if (!employees.contains(e)) {
            employees.add(e);
        }
    }

    public double getIncome() {
        return income;
    }

    public String getName() {
        return name;
    }
}
