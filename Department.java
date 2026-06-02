package companysystem;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private int id;
    private String name;
    private List<Employee> employees = new ArrayList<>();

    public Department(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addEmployee(Employee e) {
        if (!employees.contains(e)) {
            employees.add(e);
            e.setDepartment(this);
        }
    }

    public List<Employee> getEmployees() { return employees; }
    public String getName() { return name; }
    public int getId() { return id; }
}
