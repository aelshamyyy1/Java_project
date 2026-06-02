package companysystem.ui;

import companysystem.CompanySystem;
import companysystem.Role;
import dbconnect.DBConnect;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginPage extends GridPane {

    public LoginPage() {
        setAlignment(Pos.CENTER);
        setHgap(10);
        setVgap(10);
        setPadding(new Insets(25, 25, 25, 25));

        Label userLabel = new Label("Username:");
        add(userLabel, 0, 1);

        TextField userTextField = new TextField();
        add(userTextField, 1, 1);

        Label pwLabel = new Label("Password:");
        add(pwLabel, 0, 2);

        PasswordField pwBox = new PasswordField();
        add(pwBox, 1, 2);

        Label messageLabel = new Label();
        messageLabel.setTextFill(Color.RED);
        add(messageLabel, 1, 4);

        Button btn = new Button("Login");
        add(btn, 1, 3);

        btn.setOnAction(e -> {
            String username = userTextField.getText();
            String password = pwBox.getText();

            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Please enter username and password.");
                return;
            }

            try {
                Connection conn = DBConnect.getConnection();
                String sql = "SELECT role FROM users WHERE username=? AND password=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, username);
                stmt.setString(2, password);

                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    Role role = Role.valueOf(rs.getString("role"));
                    CompanySystem.showDashboard(role);
                } else {
                    messageLabel.setText("Invalid username or password!");
                }

                rs.close();
                stmt.close();
                conn.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                messageLabel.setText("Database error!");
            }
        });
    }
}
