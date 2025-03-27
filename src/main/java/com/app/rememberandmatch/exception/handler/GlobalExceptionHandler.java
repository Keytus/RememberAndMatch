package com.app.rememberandmatch.exception.handler;

import com.app.rememberandmatch.MainApplication;
import com.app.rememberandmatch.controller.ErrorController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class GlobalExceptionHandler {
    private final static String PATH_TO_ERROR_FXML = "fxml/error-view.fxml";
    private final static String ERROR_ICON_URL = "com/app/rememberandmatch/static/process-error-symbolic.256x256.png";

    public static void handleEmptyField(){
        newErrorWindow("Empty field.");
    }

    public static void handleNotEnouthWords(){
        newErrorWindow("Not enouth words");
    }

    public static void handleDuplicatedWord(){
        newErrorWindow("Duplicated word");
    }

    public static void handleUnexpectedException(Exception exception){
        newErrorWindow(exception.getMessage());
    }

    private static void newErrorWindow(String message){

        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource(PATH_TO_ERROR_FXML));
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
        stage.getIcons().add(new Image(ERROR_ICON_URL));
        stage.show();
    }
}
