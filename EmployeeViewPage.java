package companysystem.ui;

import dbconnect.DBConnect;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeViewPage extends VBox {

    private TableView<EmployeeRow> table = new TableView<>();
    private ObservableList<EmployeeRow> data = FXCollections.observableArrayList();

    public EmployeeViewPage() {
        setPadding(new Insets(20));
        setSpacing(10);

        // تعريف الأعمدة
        TableColumn<EmployeeRow, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<EmployeeRow, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<EmployeeRow, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<EmployeeRow, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(new PropertyValueFactory<>("department"));

        TableColumn<EmployeeRow, Double> salaryCol = new TableColumn<>("Salary");
        salaryCol.setCellValueFactory(new PropertyValueFactory<>("salary"));

        table.getColumns().addAll(idCol, nameCol, emailCol, deptCol, salaryCol);

        loadEmployees(); // تحميل البيانات من قاعدة البيانات

        table.setItems(data);
        getChildren().add(table);
    }

    private void loadEmployees() {
        data.clear();
        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement()) {

            String query = "SELECT e.id, e.name, e.email, d.name AS dept_name, e.salary " +
                           "FROM employee e " +
                           "LEFT JOIN department d ON e.department_id = d.id";

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String dept = rs.getString("dept_name");
                double salary = rs.getDouble("salary");

                data.add(new EmployeeRow(id, name, email, dept, salary));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    
    public static class EmployeeRow {
        private final int id;
        private final String name;
        private final String email;
        private final String department;
        private final double salary;

        public EmployeeRow(int id, String name, String email, String department, double salary) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.department = department;
            this.salary = salary;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getDepartment() { return department; }
        public double getSalary() { return salary; }
    }
}
