package com.app.rememberandmatch.controller;

import com.app.rememberandmatch.MainApplication;
import com.app.rememberandmatch.util.FileWorker;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

public class MainController {
    private final Integer wordCount = 5;
    private final List<Button> leftButtons = new ArrayList<>();
    private final List<Button> rightButtons = new ArrayList<>();

    @FXML
    private Group startGroup;

    @FXML
    private Group mainGroup;

    @FXML
    private VBox leftVBox;

    @FXML
    private VBox rightVBox;

    @FXML
    public void initialize() {
        MainApplication.dictionary = FileWorker.readDictionary();

        for (int i=0; i<wordCount; i++){
            Button leftButton = new Button();
            Button rightButton = new Button();

            setButtonsStyle(leftButton);
            setButtonsStyle(rightButton);

            leftVBox.getChildren().add(leftButton);
            rightVBox.getChildren().add(rightButton);

            leftButtons.add(leftButton);
            rightButtons.add(rightButton);
        }
        rotateWords();
    }

    @FXML
    public void onStartBtnClick() {
        startGroup.setVisible(false);
        mainGroup.setVisible(true);
    }

    @FXML
    public void onRefreshBtnClicked(){
        rotateWords();
    }

    private void setButtonsStyle(Button button){
        button.setPrefSize(250, 50);
        VBox.setMargin(button, new Insets(20, 0, 20, 0));
    }

    private void rotateWords(){
        String[] keys = MainApplication.dictionary.keySet().toArray(new String[0]);
        List<Integer> randomWordsPickSet = new ArrayList<>(IntStream.range(0, MainApplication.dictionary.size()).boxed().toList());
        List<Integer> randomLeftButtonPickSet = new ArrayList<>(IntStream.range(0, wordCount).boxed().toList());
        List<Integer> randomRightButtonPickSet = new ArrayList<>(IntStream.range(0, wordCount).boxed().toList());
        Collections.shuffle(randomWordsPickSet);
        Collections.shuffle(randomLeftButtonPickSet);
        Collections.shuffle(randomRightButtonPickSet);

        for(int i=0; i<wordCount; i++){
            leftButtons.get(randomLeftButtonPickSet.get(i)).setText(keys[randomWordsPickSet.get(i)]);
            rightButtons.get(randomRightButtonPickSet.get(i)).setText(MainApplication.dictionary.get(keys[randomWordsPickSet.get(i)]));
        }
    }

}