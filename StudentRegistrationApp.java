import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.time.LocalDate;

/**
 * Student Registration Form.
 *
 * Layout: a BorderPane with
 *   - top    : the application title
 *   - center : a GridPane holding the registration fields
 *   - bottom : a status label used for error / success messages
 *
 * Styling is supplied by style.css (loaded from the same directory):
 *   - light gray window background
 *   - green Register button
 *   - red text for error messages
 */
public class StudentRegistrationApp extends Application {

    // Status label is shared so the handlers can update it.
    private Label statusLabel;

    // Form controls are kept as fields so the validation can read them.
    private TextField idField;
    private TextField nameField;
    private TextField emailField;
    private TextField phoneField;
    private DatePicker dobPicker;
    private ToggleGroup genderGroup;
    private ComboBox<String> courseCombo;
    private ComboBox<String> yearCombo;
    private TextArea addressArea;

    @Override
    public void start(Stage primaryStage) {

        BorderPane root = new BorderPane();

        // -----------------------------------------------------------------
        // TOP: title
        // -----------------------------------------------------------------
        Label titleLabel = new Label("Student Registration Form");
        titleLabel.setId("title");
        HBox topBox = new HBox(titleLabel);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(18));
        root.setTop(topBox);

        // -----------------------------------------------------------------
        // CENTER: GridPane with the form fields
        // -----------------------------------------------------------------
        GridPane grid = new GridPane();
        grid.setId("formGrid");
        grid.setHgap(12);
        grid.setVgap(14);
        grid.setPadding(new Insets(22));
        grid.setAlignment(Pos.CENTER);

        int row = 0;

        // Student ID
        grid.add(new Label("Student ID:"), 0, row);
        idField = new TextField();
        idField.setPromptText("e.g. STU-2026-001");
        grid.add(idField, 1, row);
        row++;

        // Full name
        grid.add(new Label("Full Name:"), 0, row);
        nameField = new TextField();
        nameField.setPromptText("First Last");
        grid.add(nameField, 1, row);
        row++;

        // Email
        grid.add(new Label("Email:"), 0, row);
        emailField = new TextField();
        emailField.setPromptText("name@college.edu");
        grid.add(emailField, 1, row);
        row++;

        // Phone
        grid.add(new Label("Phone:"), 0, row);
        phoneField = new TextField();
        phoneField.setPromptText("+1 555 0100");
        grid.add(phoneField, 1, row);
        row++;

        // Date of birth
        grid.add(new Label("Date of Birth:"), 0, row);
        dobPicker = new DatePicker();
        grid.add(dobPicker, 1, row);
        row++;

        // Gender (radio buttons)
        grid.add(new Label("Gender:"), 0, row);
        genderGroup = new ToggleGroup();
        RadioButton male = new RadioButton("Male");
        RadioButton female = new RadioButton("Female");
        RadioButton other = new RadioButton("Other");
        male.setToggleGroup(genderGroup);
        female.setToggleGroup(genderGroup);
        other.setToggleGroup(genderGroup);
        HBox genderBox = new HBox(14, male, female, other);
        grid.add(genderBox, 1, row);
        row++;

        // Course
        grid.add(new Label("Course:"), 0, row);
        courseCombo = new ComboBox<>();
        courseCombo.getItems().addAll(
                "Computer Science",
                "Mechanical Engineering",
                "Electrical Engineering",
                "Civil Engineering",
                "Business Administration",
                "Medicine");
        courseCombo.setPromptText("Select course");
        grid.add(courseCombo, 1, row);
        row++;

        // Year
        grid.add(new Label("Year:"), 0, row);
        yearCombo = new ComboBox<>();
        yearCombo.getItems().addAll("1st Year", "2nd Year", "3rd Year", "4th Year");
        grid.add(yearCombo, 1, row);
        row++;

        // Address
        grid.add(new Label("Address:"), 0, row);
        addressArea = new TextArea();
        addressArea.setPrefRowCount(3);
        addressArea.setPromptText("Street, City, State, ZIP");
        grid.add(addressArea, 1, row);
        row++;

        // Buttons
        Button registerBtn = new Button("Register");
        registerBtn.setId("registerBtn");
        registerBtn.setDefaultButton(true);
        registerBtn.setOnAction(e -> handleRegister());

        Button clearBtn = new Button("Clear");
        clearBtn.setId("clearBtn");
        clearBtn.setOnAction(e -> handleClear());

        HBox buttonBox = new HBox(12, registerBtn, clearBtn);
        buttonBox.setAlignment(Pos.CENTER);
        GridPane.setHalignment(buttonBox, HPos.CENTER);
        grid.add(buttonBox, 0, row, 2, 1);

        root.setCenter(grid);

        // -----------------------------------------------------------------
        // BOTTOM: status label (red for errors, green for success)
        // -----------------------------------------------------------------
        statusLabel = new Label(" ");
        statusLabel.setId("statusLabel");
        statusLabel.getStyleClass().add("error"); // default state is error-style
        HBox bottomBox = new HBox(statusLabel);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(12));
        root.setBottom(bottomBox);

        // -----------------------------------------------------------------
        // Scene + stylesheet
        // -----------------------------------------------------------------
        Scene scene = new Scene(root, 620, 720);
        scene.getStylesheets().add(
                getClass().getResource("style.css").toExternalForm());

        primaryStage.setTitle("Student Registration");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /** Validate the form and either report an error or confirm registration. */
    private void handleRegister() {
        String id    = idField.getText().trim();
        String name  = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (id.isEmpty()) {
            showError("Error: Student ID is required.");
            return;
        }
        if (name.isEmpty()) {
            showError("Error: Full Name is required.");
            return;
        }
        if (email.isEmpty() || !email.contains("@") || !email.contains(".")) {
            showError("Error: Please enter a valid email address.");
            return;
        }
        if (phone.isEmpty()) {
            showError("Error: Phone number is required.");
            return;
        }
        if (dobPicker.getValue() == null
                || dobPicker.getValue().isAfter(LocalDate.now())) {
            showError("Error: Select a valid date of birth.");
            return;
        }
        if (genderGroup.getSelectedToggle() == null) {
            showError("Error: Please select a gender.");
            return;
        }
        if (courseCombo.getValue() == null) {
            showError("Error: Please choose a course.");
            return;
        }
        if (yearCombo.getValue() == null) {
            showError("Error: Please choose a year.");
            return;
        }
        if (addressArea.getText().trim().isEmpty()) {
            showError("Error: Address cannot be empty.");
            return;
        }

        // All checks passed -> show success in green.
        statusLabel.getStyleClass().setAll("success");
        statusLabel.setText("Registered: " + name + " (" + id
                + ") - " + courseCombo.getValue() + ", " + yearCombo.getValue());
    }

    /** Show an error message in red. */
    private void showError(String message) {
        statusLabel.getStyleClass().setAll("error");
        statusLabel.setText(message);
    }

    /** Reset every field and clear the status label. */
    private void handleClear() {
        idField.clear();
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        dobPicker.setValue(null);
        genderGroup.selectToggle(null);
        courseCombo.setValue(null);
        yearCombo.setValue(null);
        addressArea.clear();
        statusLabel.getStyleClass().setAll("error");
        statusLabel.setText(" ");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
