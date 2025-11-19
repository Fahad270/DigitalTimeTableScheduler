import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

public class Main extends Application {

    TableView<TimetableEntry> table = new TableView<>();

    @Override
    public void start(Stage stage) {

        // Creating TABLE columns
        // Creating the col and assigning the col name
        TableColumn<TimetableEntry, String> colClass = new TableColumn<>("Class");
        // Assigning col values to the cols where the property is passed and JAVFX will
        // search for the getter directly!!because of the naming convention
        colClass.setCellValueFactory(new PropertyValueFactory<>("className"));

        TableColumn<TimetableEntry, String> colTeacher = new TableColumn<>("Teacher");
        // propertyVakye factory simply reads a property from the object by calling its
        // getter
        colTeacher.setCellValueFactory(new PropertyValueFactory<>("teacherName"));
        // setCellValueFactory() specifies which property of the data object the column
        // should it display
        TableColumn<TimetableEntry, String> colSubject = new TableColumn<>("Subject");
        colSubject.setCellValueFactory(new PropertyValueFactory<>("subjectName"));

        TableColumn<TimetableEntry, Integer> colRoom = new TableColumn<>("Room");
        colRoom.setCellValueFactory(new PropertyValueFactory<>("roomNo"));

        TableColumn<TimetableEntry, String> colDay = new TableColumn<>("Day");
        colDay.setCellValueFactory(new PropertyValueFactory<>("day"));

        TableColumn<TimetableEntry, Integer> colTime = new TableColumn<>("Time Slot");
        colTime.setCellValueFactory(new PropertyValueFactory<>("slot"));

        table.getColumns().addAll(colClass, colTeacher, colSubject, colRoom, colDay, colTime);
        table.setPrefHeight(500);

        // creating button and seting action listener omn it
        Button btnGenerate = new Button("Generate Timetable");
        btnGenerate.setStyle("-fx-font-size: 16px; -fx-padding: 10;");

        btnGenerate.setOnAction(e -> {
            Scheduler.generateTimetable();
            loadData();
        });

        // created a vertical layout with 10px of space and 20pxx of padding everywhere
        // and btn and table added using addAll() meth!

        VBox root = new VBox(10);
        root.setStyle("-fx-padding: 20;");
        root.getChildren().addAll(btnGenerate, table);

        loadData(); // loads existing data

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("School Timetable Scheduler");
        stage.setScene(scene);
        stage.show();
    }

    private void loadData() {
        ObservableList<TimetableEntry> data = FXCollections.observableArrayList(DBHelper.getTimetableEntries());
        table.setItems(data);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
