package com.app.rememberandmatch.service;

import com.app.rememberandmatch.MainApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import lombok.Getter;

import java.io.IOException;

@Getter
public class SceneManager {
    private Scene mainScene;
    private Scene dictionaryScene;

    public void loadScenes() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/main-view.fxml"));
        this.mainScene = new Scene(fxmlLoader.load());
        fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/dictionary-view.fxml"));
        this.dictionaryScene = new Scene(fxmlLoader.load());
    }

    public void changeSceneToMain(){
        MainApplication.stage.setScene(mainScene);
    }

    public void changeSceneToDictionary(){
        MainApplication.stage.setScene(dictionaryScene);
    }
}
