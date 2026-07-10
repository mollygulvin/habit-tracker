module com.habittracker {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.habittracker to javafx.fxml;
    exports com.habittracker;
}
