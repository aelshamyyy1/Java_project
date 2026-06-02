package companysystem.ui;

import dbconnect.DBConnect;
import javafx.geometry.Insets;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.BorderPane;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

public class TargetAlgorithmPage extends BorderPane {

    public TargetAlgorithmPage() {
        setPadding(new Insets(20));

        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Month");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Performance");

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Department Monthly Performance");

        // load the departments
        Map<Integer, XYChart.Series<String, Number>> seriesMap = new HashMap<>();

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement()) {

            // create result for each departments
            ResultSet deptRs = stmt.executeQuery("SELECT id, name FROM department");
            while (deptRs.next()) {
                int id = deptRs.getInt("id");
                String name = deptRs.getString("name");

                XYChart.Series<String, Number> series = new XYChart.Series<>();
                series.setName(name);
                seriesMap.put(id, series);
                barChart.getData().add(series);
            }

            // load the monthly departments preformane
            ResultSet perfRs = stmt.executeQuery(
                    "SELECT department_id, month, performance FROM monthly_performance"
            );

            while (perfRs.next()) {
                int deptId = perfRs.getInt("department_id");
                String month = perfRs.getString("month");
                int performance = perfRs.getInt("performance");

                seriesMap.get(deptId)
                        .getData()
                        .add(new XYChart.Data<>(month, performance));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        setCenter(barChart);
    }
}
