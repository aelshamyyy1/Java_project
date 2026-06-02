package companysystem;

import java.util.ArrayList;
import java.util.List;

public abstract class Employee extends Person {
    protected Department department;
    protected Role role;
    protected String type;
    protected List<Project> projects = new ArrayList<>();

    public Employee(int id, String name, String email, Department department, Role role, String type) {
        super(id, name, email);
        this.department = department;
        this.role = role;
        this.type = type;
        if (department != null) department.addEmployee(this);
    }

    public Department getDepartment() { return department; }
    public Role getRole() { return role; }
    public String getType() { return type; }
    public List<Project> getProjects() { return projects; }

    public void assignProject(Project p) {
        if (!projects.contains(p)) projects.add(p);
    }

    public void setDepartment(Department dept) { this.department = dept; }

    public abstract double calculateSalary();
}
