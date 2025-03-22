package com.app.rememberandmatch.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ErrorController {

    @FXML
    private ImageView imageView;

    @FXML
    private TextArea textArea;

    @FXML
    private Button okBtn;

    @FXML
    public void initialize() {
        imageView.setImage(new Image("com/app/rememberandmatch/static/megumin3.jpg"));
    }

    @FXML
    public void onOkBtnClicked(ActionEvent event) {
        okBtn.getScene().getWindow().hide();
    }

    public void writeErrorMessage(String message){
        textArea.appendText(message);
    }
}
