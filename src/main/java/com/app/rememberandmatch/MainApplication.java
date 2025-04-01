package com.app.rememberandmatch;

import com.app.rememberandmatch.service.DictionaryService;
import com.app.rememberandmatch.service.SceneManager;
import com.app.rememberandmatch.util.FileWorker;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    private final static String APP_ICON_URL = "com/app/rememberandmatch/static/R&M.PNG";
    public static final SceneManager sceneManager = new SceneManager();
    public static final DictionaryService dictionaryService = new DictionaryService();
    public static Stage stage;

    @Override
    public void start(Stage stage) throws IOException {
        MainApplication.stage = stage;
        sceneManager.loadScenes();
        stage.setTitle("Remember&Match");
        stage.getIcons().add(new Image(APP_ICON_URL));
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