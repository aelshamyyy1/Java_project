package companysystem.ui;

import companysystem.CompanySystem;
import companysystem.Role;
import javafx.geometry.Insets;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class Dashboard extends BorderPane {

    private Role currentRole;

    public Dashboard(Role role) {
        this.currentRole = role;

        VBox menu = new VBox(15);
        menu.setPadding(new Insets(20));
        menu.setStyle("-fx-background-color: #2c3e50;");

        Button empBtn = createMenuButton("Employees");
        Button projBtn = createMenuButton("Projects");
        Button financeBtn = createMenuButton("Finance");
        Button targetBtn = createMenuButton("Target Algorithm");
        Button logoutBtn = createMenuButton("Logout");

        
        if (role == Role.MANAGER) {
            empBtn.setOnAction(e -> setCenter(new EmployeeViewPage()));
            financeBtn.setOnAction(e -> setCenter(new FinancePage()));
        } else {
            empBtn.setDisable(true);    // Employees button disabled for non-managers
            financeBtn.setDisable(true); // Finance button disabled for non-managers
        }

        
        projBtn.setOnAction(e -> setCenter(new ProjectManagementPage(role)));

        // Target Algorithm with chart
        targetBtn.setOnAction(e -> setCenter(createTargetAlgorithmGraph()));

        logoutBtn.setOnAction(e -> CompanySystem.showLogin());

        menu.getChildren().addAll(empBtn, projBtn, financeBtn, targetBtn, logoutBtn);
        setLeft(menu);

        setCenter(new javafx.scene.control.Label("Welcome to Company Dashboard"));
    }

    private Button createMenuButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(180);
        btn.setFont(Font.font(14));
        btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;"));
        return btn;
    }

    
    private BorderPane createTargetAlgorithmGraph() {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Department");
        yAxis.setLabel("Performance (%)");

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Target Performance");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("targets");

        
        series.getData().add(new XYChart.Data<>("HR", 75));
        series.getData().add(new XYChart.Data<>("Marketing", 90));
        series.getData().add(new XYChart.Data<>("IT", 60));
        series.getData().add(new XYChart.Data<>("Finance", 85));

        barChart.getData().add(series);

        BorderPane pane = new BorderPane();
        pane.setCenter(barChart);
        return pane;
    }
}
