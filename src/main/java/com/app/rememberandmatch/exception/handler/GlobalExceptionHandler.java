package com.app.rememberandmatch.exception.handler;

import com.app.rememberandmatch.MainApplication;
import com.app.rememberandmatch.controller.ErrorController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class GlobalExceptionHandler {

    public static void handleEmptyField(){
        newErrorWindow("Empty field.");
    }

    public static void handleNotEnouthWords(){
        newErrorWindow("Not enouth words");
    }

    public static void handleDuplicatedWord(){
        newErrorWindow("Duplicated word");
    }

    private static void newErrorWindow(String message){

        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/error-view.fxml"));
        Scene errorScene;
        try {
            errorScene = new Scene(fxmlLoader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        ErrorController errorController = fxmlLoader.getController();
        errorController.writeErrorMessage(message);

        Stage stage = new Stage();
        stage.setTitle("Error");
        stage.setScene(errorScene);
        stage.show();
    }
}
