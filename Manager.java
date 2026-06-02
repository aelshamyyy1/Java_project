package companysystem;

public class Manager extends FullTimeEmployee {

    public Manager(int id, String name, String email, Department department,
                   double salary, double bonus) {
        super(id, name, email, department, Role.MANAGER, "FullTime", salary, bonus);
    }

    public void assignEmployeeToDepartment(Employee emp, Department dept) {
        if (emp != null && dept != null) {
            dept.addEmployee(emp);
            emp.setDepartment(dept); // لضمان تحديث الـ Department للموظف
        }
    }
}
