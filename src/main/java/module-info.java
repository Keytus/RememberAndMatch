module com.app.rememberandmatch {
    requires javafx.controls;
    requires javafx.fxml;
    requires lombok;
    requires com.fasterxml.jackson.databind;


    opens com.app.rememberandmatch to javafx.fxml;
    exports com.app.rememberandmatch;
    exports com.app.rememberandmatch.controller;
    exports com.app.rememberandmatch.service;
    exports com.app.rememberandmatch.model;
    opens com.app.rememberandmatch.controller to javafx.fxml;
}