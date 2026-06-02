
import javafx.application.Application;    // question 1 2025/1
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class CalculatorGUI extends Application {

    @Override
    public void start(Stage stage) {

        // Labels
        Label l1 = new Label("Username");
        Label l2 = new Label("Password");

        // TextFields
        TextField t1 = new TextField();      // username input
        PasswordField t2 = new PasswordField(); // password input

        // Buttons
        Button b1 = new Button("Login");
        Button b2 = new Button("Cancel");

        // Layout
        GridPane gp = new GridPane();
        gp.setHgap(10);
        gp.setVgap(10);

        // Add components to GridPane
        gp.add(l1, 0, 0);
        gp.add(t1, 1, 0);

        gp.add(l2, 0, 1);
        gp.add(t2, 1, 1);

        gp.add(b1, 1, 2);
        gp.add(b2, 2, 2);

        // Scene and Stage
        Scene scene = new Scene(gp, 300, 250);
        stage.setScene(scene);
        stage.setTitle("Login Page");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
