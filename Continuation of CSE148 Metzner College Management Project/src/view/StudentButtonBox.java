package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class StudentButtonBox extends VBox {
    // CRUD Buttons (on person)
    private Button btnInsert = new Button("Insert");
    private Button btnUpdate = new Button("Update");

    // Utilities
    private Button btnBackup = new Button("Backup");
    private Button btnRestore = new Button("Restore");
    private Button btnClear = new Button("Clear Form"); // *** NEW BUTTON ***

    public StudentButtonBox() {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(10);
        this.setPadding(new Insets(20, 0, 0, 0));

        // --- Row 1: Insert/Update ---
        HBox crudBox = new HBox(10);
        crudBox.setAlignment(Pos.CENTER);
        crudBox.getChildren().addAll(btnInsert, btnUpdate);

        // --- Row 2: Utilities ---
        HBox utilBox = new HBox(10);
        utilBox.setAlignment(Pos.CENTER);
        // Include the new button here
        utilBox.getChildren().addAll(new Label("Utils:"), btnBackup, btnRestore, btnClear); 

        this.getChildren().addAll(crudBox, utilBox);
    }

    // Getters 
    public Button getBtnInsert() { return btnInsert; }
    public Button getBtnUpdate() { return btnUpdate; }
    public Button getBtnBackup() { return btnBackup; }
    public Button getBtnRestore() { return btnRestore; }
    public Button getBtnClear() { return btnClear; } // *** NEW GETTER ***
}