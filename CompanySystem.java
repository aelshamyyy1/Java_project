import javafx.application.Application; // q1 and 2   2025/6 
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Calculator extends Application {

    double memory = 0;   // Q2: store Memory (M+)

    public void start(Stage stage) {

        // Q1: Labels
        Label l1 = new Label("First");
        Label l2 = new Label("Second");
        Label l3 = new Label("Result");

        // Q1: TextFields
        TextField t1 = new TextField();   // first number
        TextField t2 = new TextField();   // second number
        TextField t3 = new TextField();   // result

        // Q1: Buttons (5 buttons as required)
        Button b1 = new Button("+");
        Button b2 = new Button("-");
        Button b3 = new Button("*");
        Button b4 = new Button("M+");
        Button b5 = new Button("C");      // Button 5: Clear

        // Q1: Layout
        GridPane gp = new GridPane();

        gp.add(l1, 0, 0);
        gp.add(t1, 1, 0);

        gp.add(l2, 0, 1);
        gp.add(t2, 1, 1);

        gp.add(l3, 0, 2);
        gp.add(t3, 1, 2);

        gp.add(b1, 0, 3);
        gp.add(b2, 1, 3);
        gp.add(b3, 2, 3);

        gp.add(b4, 0, 4);
        gp.add(b5, 1, 4);

        // Q2: Memory Plus (M+)
        b4.setOnAction(e -> {
            memory = Double.parseDouble(t3.getText()); // store result
            t3.clear();                                // clear result
        });

        // Q2: Add
        b1.setOnAction(e -> {
            double x = Double.parseDouble(t1.getText());
            double y = Double.parseDouble(t2.getText());
            t3.setText("" + (memory + x + y));
        });

        // Q2: Subtract
        b2.setOnAction(e -> {
            double x = Double.parseDouble(t1.getText());
            double y = Double.parseDouble(t2.getText());
            t3.setText("" + (memory - (x + y)));
        });

        // Q2: Multiply
        b3.setOnAction(e -> {
            double x = Double.parseDouble(t1.getText());
            double y = Double.parseDouble(t2.getText());
            t3.setText("" + (memory * x * y));
        });

        // Q2: Clear Button (C)
        b5.setOnAction(e -> {
            t1.clear();    // clear first number
            t2.clear();    // clear second number
            t3.clear();    // clear result
            memory = 0;    // reset memory
        });

        // Q1: Scene and Stage
        stage.setScene(new Scene(gp, 300, 250));
        stage.setTitle("Calculator");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
