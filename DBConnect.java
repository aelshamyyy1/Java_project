package dbconnect;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
    private static final String URL = "jdbc:mysql://localhost:3306/company_system";
    private static final String USER = "root";  // عدّل حسب المستخدم بتاعك
    private static final String PASS = "Abdo123";      // عدّل حسب الباسورد بتاعك

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
