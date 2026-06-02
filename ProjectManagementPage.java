package companysystem.ui;

import dbconnect.DBConnect;
import companysystem.Role;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProjectManagementPage extends VBox {

    private TableView<ProjectRow> table;
    private Role userRole; // دور المستخدم الحالي

    public ProjectManagementPage(Role userRole) {
        this.userRole = userRole;

        this.setSpacing(15);
        this.setPadding(new Insets(20));

        table = new TableView<>();
        setupTable();

        // فقط إذا كان المستخدم ليس Employee
        if (userRole != Role.EMPLOYEE) {
            Button addBtn = new Button("Add Project");
            addBtn.setOnAction(e -> showAddProjectDialog());
            this.getChildren().addAll(addBtn, table);
        } else {
            // Employee فقط يرى الجدول
            this.getChildren().add(table);
        }

        loadProjects();
    }

    private void setupTable() {
        TableColumn<ProjectRow, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<ProjectRow, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<ProjectRow, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));

        TableColumn<ProjectRow, Double> incomeCol = new TableColumn<>("Income");
        incomeCol.setCellValueFactory(new PropertyValueFactory<>("income"));

        table.getColumns().addAll(idCol, nameCol, descCol, incomeCol);

        // إذا المستخدم مش Employee، نضيف عمود Delete
        if (userRole != Role.EMPLOYEE) {
            TableColumn<ProjectRow, Void> actionCol = new TableColumn<>("Action");
            actionCol.setCellFactory(param -> new TableCell<>() {
                private final Button deleteBtn = new Button("Delete");

                {
                    deleteBtn.setOnAction(e -> {
                        ProjectRow project = getTableView().getItems().get(getIndex());
                        deleteProject(project.getId());
                    });
                }

                @Override
                protected void updateItem(Void item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty) {
                        setGraphic(null);
                    } else {
                        setGraphic(deleteBtn);
                    }
                }
            });
            table.getColumns().add(actionCol);
        }
    }

    private void loadProjects() {
        ObservableList<ProjectRow> data = FXCollections.observableArrayList();
        String query = "SELECT id, name, description, income FROM projects";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String desc = rs.getString("description");
                double income = rs.getDouble("income");

                data.add(new ProjectRow(id, name, desc, income));
            }

            table.setItems(data);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void showAddProjectDialog() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Add New Project");

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));

        HBox nameBox = new HBox(10);
        Label nameLabel = new Label("Project Name:");
        TextField nameField = new TextField();
        nameField.setPrefWidth(200);
        nameBox.getChildren().addAll(nameLabel, nameField);

        HBox descBox = new HBox(10);
        Label descLabel = new Label("Description:");
        TextField descField = new TextField();
        descField.setPrefWidth(200);
        descBox.getChildren().addAll(descLabel, descField);

        HBox incomeBox = new HBox(10);
        Label incomeLabel = new Label("Income:");
        TextField incomeField = new TextField();
        incomeField.setPrefWidth(200);
        incomeBox.getChildren().addAll(incomeLabel, incomeField);

        Button saveBtn = new Button("Save");
        saveBtn.setPrefWidth(100);
        saveBtn.setOnAction(e -> {
            String name = nameField.getText();
            String desc = descField.getText();
            double income;

            try {
                income = Double.parseDouble(incomeField.getText());
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Income must be a number");
                alert.showAndWait();
                return;
            }

            String query = "INSERT INTO projects (name, description, income) VALUES (?, ?, ?)";
            try (Connection conn = DBConnect.getConnection();
                 PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setString(1, name);
                ps.setString(2, desc);
                ps.setDouble(3, income);
                ps.executeUpdate();

                loadProjects();
                dialog.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR, "Error saving project");
                alert.showAndWait();
            }
        });

        root.getChildren().addAll(nameBox, descBox, incomeBox, saveBtn);

        Scene scene = new Scene(root);
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private void deleteProject(int projectId) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this project?", ButtonType.YES, ButtonType.NO);
        confirm.showAndWait();

        if (confirm.getResult() == ButtonType.YES) {
            String query = "DELETE FROM projects WHERE id = ?";
            try (Connection conn = DBConnect.getConnection();
                 PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setInt(1, projectId);
                ps.executeUpdate();
                loadProjects();
            } catch (Exception ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR, "Error deleting project");
                alert.showAndWait();
            }
        }
    }

    public static class ProjectRow {
        private final int id;
        private final String name;
        private final String description;
        private final double income;

        public ProjectRow(int id, String name, String description, double income) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.income = income;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public double getIncome() { return income; }
    }
}
