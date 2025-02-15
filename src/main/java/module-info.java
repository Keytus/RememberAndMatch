module com.app.rememberandmatch {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.app.rememberandmatch to javafx.fxml;
    exports com.app.rememberandmatch;
}