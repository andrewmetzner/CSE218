package app;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.*;
import view.CourseForm;
import view.StudentButtonBox;
import view.StudentForm;

import java.io.File;
import java.util.Optional;

public class App extends Application {

    // --- ID Components (Managed in Controller for specific layout) ---
    private TextField tfId = new TextField();
    private Button btnSearch = new Button("Search"); 
    private Button btnRemove = new Button("Remove");
    // ----------------------------------------------------------------

    // The Views
    private StudentForm formView;
    private StudentButtonBox buttonView;
    private CourseForm courseView; 
    
    // The Model
    private PersonBag personBag;

    // State variable to hold the currently displayed student for Course Management
    private Student currentStudent = null; 

    @Override
    public void start(Stage primaryStage) {
        // 1. Initialize Model and load data
        personBag = PersonBag.getPersonBag();

        // 2. Initialize Views
        formView = new StudentForm();
        buttonView = new StudentButtonBox();
        courseView = new CourseForm(); 
        
        tfId.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.length() > 8) {
                tfId.setText(oldValue); // Revert to the old value if the new input exceeds 8 chars
            }
        });
        
        // text field is wide enough for 8 digits
        tfId.setMaxWidth(80); 
        // ***************************************************************
        
        // 3. Layout Views
        BorderPane root = new BorderPane();
        VBox leftPane = new VBox(20);
        leftPane.setPadding(new Insets(20));
        
        // ID Layout: Text field on top, buttons underneath
        VBox idContainer = new VBox(5);
        idContainer.setPadding(new Insets(0, 0, 10, 0));
        idContainer.setAlignment(Pos.CENTER_LEFT);
        
        // ID Input
        HBox idInput = new HBox(10);
        idInput.setAlignment(Pos.CENTER_LEFT);
        tfId.setPromptText("Enter ID");
        idInput.getChildren().addAll(new Label("ID:"), tfId);
        
        // Search/Remove Buttons (UNDER ID Input)
        HBox idButtons = new HBox(10);
        idButtons.setAlignment(Pos.CENTER_LEFT);
        idButtons.getChildren().addAll(btnSearch, btnRemove);
        
        idContainer.getChildren().addAll(idInput, idButtons);
        // ******************************************************

        // Combine ID, Form, and General Buttons
        leftPane.getChildren().addAll(idContainer, formView, buttonView);
        
        root.setLeft(leftPane);
        root.setCenter(courseView);
        
        root.setPadding(new Insets(10));

        // 4. Attach Event Handlers (Controller Logic)
        buttonView.getBtnInsert().setOnAction(e -> insertStudent());
        buttonView.getBtnUpdate().setOnAction(e -> updateStudent());
        buttonView.getBtnBackup().setOnAction(e -> backupData());
        buttonView.getBtnRestore().setOnAction(e -> restoreData());
        
        btnSearch.setOnAction(e -> searchStudent());
        btnRemove.setOnAction(e -> removeStudent());
        
        courseView.getBtnAddCourse().setOnAction(e -> addCourseToStudent()); 
        courseView.getBtnRemoveCourse().setOnAction(e -> removeCourseFromStudent());
        
        btnSearch.setOnAction(e -> searchStudent());
	    btnRemove.setOnAction(e -> removeStudent());
	
	    courseView.getBtnAddCourse().setOnAction(e -> addCourseToStudent()); 
	
	    buttonView.getBtnClear().setOnAction(e -> clearAllFields()); // *** NEW HANDLER ***

        // 5. Handle Persistence on Close (Backup)
        primaryStage.setOnCloseRequest(e -> {
            personBag.save();
            Platform.exit();
        });

        Scene scene = new Scene(root, 900, 500); 
        primaryStage.setTitle("College Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
	    
    }
    
    private void removeCourseFromStudent() {
        if (currentStudent == null) {
            showAlert(Alert.AlertType.ERROR, "Error", "Please Search for a Student (by ID) first.");
            return;
        }

        String courseName = courseView.getTfCourseName().getText().trim();
        
        if (courseName.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter the Course Name to remove.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Remove course '" + courseName + "' from student " + currentStudent.getId() + "?");
        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            
            Course[] removed = currentStudent.getMiniStudentCourseBag().remove(
                c -> c.getCourseName().equalsIgnoreCase(courseName)
            );

            if (removed.length > 0) {
                courseView.getTaCourseDisplay().setText(currentStudent.getMiniStudentCourseBag().toString());
                personBag.save();
                courseView.clearCourseFields();
                showAlert(Alert.AlertType.INFORMATION, "Success", "Course '" + courseName + "' removed.");
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "Course '" + courseName + "' not found for this student.");
            }
        }
    }
    
    /**
     * Clears all input fields across the Student Form and Course Form, 
     * resets the currentStudent state, and clears the output area.
     */
    private void clearAllFields() {
        // 1. Clear ID field (local to App)
        tfId.clear();
        
        // 2. Clear Student Form fields (uses StudentForm helper)
        formView.clearAll();
        
        // 3. Clear Course Form input fields (uses CourseForm helper)
        courseView.clearCourseFields();
        
        // 4. Clear output/display area
        courseView.getTaCourseDisplay().clear();
        
        // 5. Reset the Controller state
        currentStudent = null;
        
        showAlert(Alert.AlertType.INFORMATION, "Cleared", "Form fields and current student selection cleared.");
    }

    private void insertStudent() {
        try {
            String fn = formView.getTfFirstName().getText();
            String ln = formView.getTfLastName().getText();
            Major major = formView.getCbMajor().getValue();
            String gpaText = formView.getTfGpa().getText();

            if (fn.isEmpty() || ln.isEmpty() || major == null || gpaText.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Error", "Please fill in all Student fields.");
                return;
            }

            double gpa = Double.parseDouble(gpaText);
            Student s = new Student(fn, ln, major, gpa);
            personBag.insert(s);
            personBag.save(); 

            showAlert(Alert.AlertType.INFORMATION, "Success", "Student inserted! ID: " + s.getId());
            formView.clearAll();

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "GPA must be a number.");
        }
    }

    private void searchStudent() {
        String id = tfId.getText().trim();
        Person p = personBag.searchById(id);
        
        if (id.length() != 8) {
             showAlert(Alert.AlertType.WARNING, "Input Error", "ID must be exactly 8 digits to search.");
             return;
        }

        if (p != null) {
            formView.getTfFirstName().setText(p.getName().getFirstName());
            formView.getTfLastName().setText(p.getName().getLastName());
            
            if (p instanceof Student s) { 
                currentStudent = s; 
                formView.getTfGpa().setText(String.valueOf(s.getGpa()));
                formView.getCbMajor().setValue(s.getMajor());
                courseView.getTaCourseDisplay().setText(s.getMiniStudentCourseBag().toString()); 
            } else {
                 currentStudent = null;
                 courseView.getTaCourseDisplay().setText("Person is not a Student. No Course Bag available.");
            }
        } else {
            showAlert(Alert.AlertType.WARNING, "Not Found", "No person found with ID: " + id);
            formView.clearAll();
            currentStudent = null; 
            courseView.getTaCourseDisplay().clear();
        }
    }
    
    private void updateStudent() {
        String id = tfId.getText().trim();

        if (id.length() != 8) {
             showAlert(Alert.AlertType.WARNING, "Input Error", "ID must be exactly 8 digits to update.");
             return;
        }
        
        Person p = personBag.searchById(id);

        if (p != null) {
            p.getName().setFirstName(formView.getTfFirstName().getText());
            p.getName().setLastName(formView.getTfLastName().getText());

            if (p instanceof Student s) {
                try {
                    s.setGpa(Double.parseDouble(formView.getTfGpa().getText()));
                    s.setMajor(formView.getCbMajor().getValue());
                } catch (NumberFormatException e) {
                    showAlert(Alert.AlertType.ERROR, "Error", "Invalid GPA format.");
                    return;
                }
            }
            personBag.save(); 
            showAlert(Alert.AlertType.INFORMATION, "Success", "Person updated successfully.");
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Cannot update. ID not found.");
        }
    }

    private void removeStudent() {
        String id = tfId.getText().trim();
        
        if (id.length() != 8) {
             showAlert(Alert.AlertType.WARNING, "Input Error", "ID must be exactly 8 digits to remove.");
             return;
        }
        
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete ID " + id + "?");
        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            Person[] removed = personBag.remove(p -> p.getId().equals(id));
            
            if (removed.length > 0) {
                personBag.save(); 
                showAlert(Alert.AlertType.INFORMATION, "Success", "Person removed.");
                formView.clearAll();
                tfId.clear();
                currentStudent = null;
                courseView.getTaCourseDisplay().clear();
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed", "ID not found.");
            }
        }
    }

    private void addCourseToStudent() {
        if (currentStudent == null) {
            showAlert(Alert.AlertType.ERROR, "Error", "Please Search for a Student (by ID) first.");
            return;
        }

        try {
            String name = courseView.getTfCourseName().getText();
            String title = courseView.getTfCourseTitle().getText();
            String desc = courseView.getTfCourseDescription().getText();
            String creditsText = courseView.getTfCourseCredits().getText();
            CourseStatus status = courseView.getCbCourseStatus().getValue();
            
            if (name.isEmpty() || title.isEmpty() || creditsText.isEmpty() || status == null) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Course Name, Title, Credits, and Status are required.");
                return;
            }
            
            double credits = Double.parseDouble(creditsText);
            
            Course newCourse = new Course(name, title, desc, credits, status);
            currentStudent.getMiniStudentCourseBag().insert(newCourse);
            
            courseView.getTaCourseDisplay().setText(currentStudent.getMiniStudentCourseBag().toString());
            personBag.save();
            courseView.clearCourseFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Course added to " + currentStudent.getName().getFirstName());

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Credits must be a number.");
        }
    }
    
    private void backupData() {
        personBag.save();
        showAlert(Alert.AlertType.INFORMATION, "Backup", "Data successfully backed up to file.");
    }

    private void restoreData() {
        PersonBag loadedBag = PersonBag.load();
        
        if (loadedBag != null) {
            PersonBag.setTheBag(loadedBag);
            this.personBag = loadedBag;
            
            currentStudent = null; 
            formView.clearAll();
            tfId.clear();
            courseView.getTaCourseDisplay().clear();
            
            showAlert(Alert.AlertType.INFORMATION, "Restore", "Data successfully restored from file.");
        } else {
             showAlert(Alert.AlertType.WARNING, "Restore Failed", "Could not find a valid backup file to restore.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        File dataDir = new File("data");
        if (!dataDir.exists()) dataDir.mkdir();
        launch(args);
    }
}