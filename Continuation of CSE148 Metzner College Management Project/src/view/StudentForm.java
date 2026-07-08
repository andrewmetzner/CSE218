package view;

import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import model.Major;

public class StudentForm extends GridPane {
    // ID field is REMOVED from here and managed in App.java for specific layout
    private TextField tfFirstName = new TextField();
    private TextField tfLastName = new TextField();
    private TextField tfGpa = new TextField();
    private ComboBox<Major> cbMajor = new ComboBox<>();

    public StudentForm() {
        this.setHgap(10);
        this.setVgap(10);
        this.setAlignment(Pos.CENTER_LEFT);

        // Setup
        cbMajor.getItems().addAll(Major.values());
        cbMajor.setPromptText("Select Major");

        // Add fields to the grid (starting from row 0)
        this.add(new Label("First Name:"), 0, 0);
        this.add(tfFirstName, 1, 0);

        this.add(new Label("Last Name:"), 0, 1);
        this.add(tfLastName, 1, 1);

        this.add(new Label("Major:"), 0, 2);
        this.add(cbMajor, 1, 2);

        this.add(new Label("GPA:"), 0, 3);
        this.add(tfGpa, 1, 3);
    }

    // Getters
    public TextField getTfFirstName() { return tfFirstName; }
    public TextField getTfLastName() { return tfLastName; }
    public TextField getTfGpa() { return tfGpa; }
    public ComboBox<Major> getCbMajor() { return cbMajor; }

    // Helper to clear form
    public void clearAll() {
        tfFirstName.clear();
        tfLastName.clear();
        tfGpa.clear();
        cbMajor.setValue(null);
    }
}