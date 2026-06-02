package test;

import dbconnect.DBConnect;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestDB {
    public static void main(String[] args) {
        try (Connection con = DBConnect.getConnection()) {
            if (con != null) {
                System.out.println("Database Connected Successfully");

                String sql = "SELECT e.id, u.name, u.role, e.type, e.salary, e.hourly_rate, e.hours_worked, e.department_id " +
                             "FROM employees e JOIN users u ON e.user_id = u.id";

                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(sql);

                System.out.println("ID | Name | Role | Type | Salary | Hourly Rate | Hours Worked | Department ID");
                System.out.println("--------------------------------------------------------------------------");

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String role = rs.getString("role");
                    String type = rs.getString("type");
                    double salary = rs.getDouble("salary");
                    double hourlyRate = rs.getDouble("hourly_rate");
                    int hoursWorked = rs.getInt("hours_worked");
                    int deptId = rs.getInt("department_id");

                    System.out.printf("%d | %s | %s | %s | %.2f | %.2f | %d | %d%n",
                                      id, name, role, type, salary, hourlyRate, hoursWorked, deptId);
                }

            } else {
                System.out.println("Failed to connect to the database.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
