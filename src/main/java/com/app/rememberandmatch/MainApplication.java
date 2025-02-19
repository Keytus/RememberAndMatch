package com.app.rememberandmatch;

import com.app.rememberandmatch.service.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MainApplication extends Application {
    public static final SceneManager sceneManager = new SceneManager();
    public static Map<String, String> dictionary = new HashMap<>();
    public static Stage stage;
    @Override
    public void start(Stage stage) throws IOException {
        MainApplication.stage = stage;
        sceneManager.loadScenes();
        stage.setTitle("Remember&Match");
        stage.setScene(sceneManager.getMainScene());
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}