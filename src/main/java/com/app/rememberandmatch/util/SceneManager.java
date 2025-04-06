package com.app.rememberandmatch.util;

import com.app.rememberandmatch.MainApplication;
import com.app.rememberandmatch.controller.DictionaryController;
import com.app.rememberandmatch.controller.MainController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import lombok.experimental.UtilityClass;

import java.io.IOException;

@UtilityClass
public class SceneManager {
    private final String PATH_TO_MAIN_FXML = "fxml/main-view.fxml";
    private final String PATH_TO_DICTIONARY_FXML = "fxml/dictionary-view.fxml";
    public Scene mainScene;
    public Scene dictionaryScene;
    public MainController mainController;
    public DictionaryController dictionaryController;

    public void loadScenes() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource(PATH_TO_MAIN_FXML));
        mainScene = new Scene(fxmlLoader.load());
        mainController = fxmlLoader.getController();
        fxmlLoader = new FXMLLoader(MainApplication.class.getResource(PATH_TO_DICTIONARY_FXML));
        dictionaryScene = new Scene(fxmlLoader.load());
        dictionaryController = fxmlLoader.getController();
    }

    public void changeSceneToMain(){
        MainApplication.stage.setScene(mainScene);
    }

    public void changeSceneToDictionary(){
        MainApplication.stage.setScene(dictionaryScene);
    }
}
