package com.app.rememberandmatch.service;

import com.app.rememberandmatch.MainApplication;
import com.app.rememberandmatch.controller.DictionaryController;
import com.app.rememberandmatch.controller.MainController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import lombok.Getter;

import java.io.IOException;

@Getter
public class SceneManager {
    private final String PATH_TO_MAIN_FXML = "fxml/main-view.fxml";
    private final String PATH_TO_DICTIONARY_FXML = "fxml/dictionary-view.fxml";
    private Scene mainScene;
    private Scene dictionaryScene;
    private MainController mainController;
    private DictionaryController dictionaryController;

    public void loadScenes() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource(PATH_TO_MAIN_FXML));
        this.mainScene = new Scene(fxmlLoader.load());
        this.mainController = fxmlLoader.getController();
        fxmlLoader = new FXMLLoader(MainApplication.class.getResource(PATH_TO_DICTIONARY_FXML));
        this.dictionaryScene = new Scene(fxmlLoader.load());
        this.dictionaryController = fxmlLoader.getController();
    }

    public void changeSceneToMain(){
        MainApplication.stage.setScene(mainScene);
    }

    public void changeSceneToDictionary(){
        MainApplication.stage.setScene(dictionaryScene);
    }
}
