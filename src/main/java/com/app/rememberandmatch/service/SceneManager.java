package com.app.rememberandmatch.service;

import com.app.rememberandmatch.MainApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import lombok.Getter;

import java.io.IOException;

@Getter
public class SceneManager {
    private Scene mainScene;

    public void loadScenes() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/main-view.fxml"));
        this.mainScene = new Scene(fxmlLoader.load());
    }
}
