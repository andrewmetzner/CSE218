package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints; // Needed for Hgrow
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority; // Needed for Hgrow
import javafx.scene.layout.VBox;
import model.CourseStatus;

public class CourseForm extends VBox {
    // Controls for Course
    private TextField tfCourseName = new TextField();
    private TextField tfCourseTitle = new TextField();
    private TextField tfCourseDescription = new TextField();
    private TextField tfCourseCredits = new TextField();
    private ComboBox<CourseStatus> cbCourseStatus = new ComboBox<>();
    
    private Button btnAddCourse = new Button("Add Course");
    private Button btnRemoveCourse = new Button("Remove Course");
    
    private TextArea taCourseDisplay = new TextArea(); 

    public CourseForm() {
        this.setSpacing(10);
        this.setPadding(new Insets(10));
        this.setAlignment(Pos.TOP_LEFT);
        
        Label header = new Label("Student Course Management");
        header.setStyle("-fx-font-weight: bold;");

        GridPane courseGrid = new GridPane();
        courseGrid.setHgap(10);
        courseGrid.setVgap(5);
        
        cbCourseStatus.getItems().addAll(CourseStatus.values());
        cbCourseStatus.setPromptText("Status");
        
        HBox courseActionBox = new HBox(10);
        courseActionBox.setAlignment(Pos.CENTER_LEFT);
        courseActionBox.getChildren().addAll(btnAddCourse, btnRemoveCourse);

        // 1. Course Name Row (Row 0)
        courseGrid.add(new Label("Name:"), 0, 0);
        courseGrid.add(tfCourseName, 1, 0);
        
        // Add the HBox to the third column of the Name row
        // Column 2, Row 0
        courseGrid.add(courseActionBox, 2, 0); 
        
        // 2. Course Title (Row 1)
        courseGrid.add(new Label("Title:"), 0, 1);
        courseGrid.add(tfCourseTitle, 1, 1);
        
        // 3. Description (Row 2)
        courseGrid.add(new Label("Description:"), 0, 2);
        courseGrid.add(tfCourseDescription, 1, 2);
        
        // 4. Credits (Row 3)
        courseGrid.add(new Label("Credits:"), 0, 3);
        courseGrid.add(tfCourseCredits, 1, 3);
        
        // 5. Status (Row 4)
        courseGrid.add(new Label("Status:"), 0, 4);
        courseGrid.add(cbCourseStatus, 1, 4);
        
        // Set the column constraints to expand the course action box column (Column 2)
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        courseGrid.getColumnConstraints().addAll(new ColumnConstraints(), new ColumnConstraints(), col2);
        
        // --- END NEW BUTTON PLACEMENT ---

        // Display Area Setup
        taCourseDisplay.setEditable(false);
        taCourseDisplay.setPromptText("Courses for the currently displayed student will show here.");
        taCourseDisplay.setPrefHeight(150);
        
        // Add course grid and display area to the VBox
        this.getChildren().addAll(header, courseGrid, new Label("Student Courses:"), taCourseDisplay);
    }
    
    // Getters for Controller access (No change needed)
    public TextField getTfCourseName() { return tfCourseName; }
    public TextField getTfCourseTitle() { return tfCourseTitle; }
    public TextField getTfCourseDescription() { return tfCourseDescription; }
    public TextField getTfCourseCredits() { return tfCourseCredits; }
    public ComboBox<CourseStatus> getCbCourseStatus() { return cbCourseStatus; }
    public Button getBtnAddCourse() { return btnAddCourse; }
    public Button getBtnRemoveCourse() { return btnRemoveCourse; }
    public TextArea getTaCourseDisplay() { return taCourseDisplay; }
    
    public void clearCourseFields() {
        tfCourseName.clear();
        tfCourseTitle.clear();
        tfCourseDescription.clear();
        tfCourseCredits.clear();
        cbCourseStatus.setValue(null);
    }
}