package com.app.rememberandmatch.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ErrorController {
    private final String ERROR_IMAGE_URL = "com/app/rememberandmatch/static/megumin3.jpg";

    @FXML
    private ImageView imageView;

    @FXML
    private TextArea textArea;

    @FXML
    private Button okBtn;

    @FXML
    public void initialize() {
        imageView.setImage(new Image(ERROR_IMAGE_URL));
    }

    @FXML
    public void onOkBtnClicked(ActionEvent event) {
        okBtn.getScene().getWindow().hide();
    }

    public void writeErrorMessage(String message){
        textArea.appendText(message);
    }
}
