package companysystem.ui;

import dbconnect.DBConnect;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class FinancePage extends VBox {

    private TableView<FinanceRow> table;

    public FinancePage() {
        table = new TableView<>();
        setupTable();
        loadFinanceRecords();
        this.getChildren().add(table);
    }

    private void setupTable() {
        TableColumn<FinanceRow, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<FinanceRow, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(new PropertyValueFactory<>("department"));

        TableColumn<FinanceRow, Double> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));

        TableColumn<FinanceRow, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));

        table.getColumns().addAll(idCol, deptCol, amountCol, dateCol);
    }

    private void loadFinanceRecords() {
        ObservableList<FinanceRow> data = FXCollections.observableArrayList();
        String query = "SELECT f.id, d.name AS department_name, f.amount, f.date " +
                       "FROM finance f " +
                       "JOIN department d ON f.department_id = d.id";

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String department = rs.getString("department_name");
                double amount = rs.getDouble("amount");
                String date = rs.getDate("date").toString();

                data.add(new FinanceRow(id, department, amount, date));
            }

            table.setItems(data);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static class FinanceRow {
        private final int id;
        private final String department;
        private final double amount;
        private final String date;

        public FinanceRow(int id, String department, double amount, String date) {
            this.id = id;
            this.department = department;
            this.amount = amount;
            this.date = date;
        }

        public int getId() { return id; }
        public String getDepartment() { return department; }
        public double getAmount() { return amount; }
        public String getDate() { return date; }
    }
}
