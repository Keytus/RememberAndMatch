package com.app.rememberandmatch;

import com.app.rememberandmatch.model.Word;
import com.app.rememberandmatch.service.DictionaryService;
import com.app.rememberandmatch.service.SceneManager;
import com.app.rememberandmatch.util.FileWorker;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainApplication extends Application {
    public static final SceneManager sceneManager = new SceneManager();
    public static final DictionaryService dictionaryService = new DictionaryService();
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

    @Override
    public void stop(){
        FileWorker.writeDictionary(dictionaryService.dictionary);
    }
}