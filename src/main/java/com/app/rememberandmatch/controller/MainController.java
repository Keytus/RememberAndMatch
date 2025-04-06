package com.app.rememberandmatch.controller;

import com.app.rememberandmatch.MainApplication;
import com.app.rememberandmatch.exception.NotEnouthWordsException;
import com.app.rememberandmatch.exception.handler.GlobalExceptionHandler;
import com.app.rememberandmatch.model.Word;
import com.app.rememberandmatch.util.FileWorker;
import com.app.rememberandmatch.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MainController {
    private final String ACTIVE_BUTTON_STYLE_NAME = "active-button";
    private final Integer wordCount = 5;
    private final List<Button> leftButtons = new ArrayList<>();
    private final List<Button> rightButtons = new ArrayList<>();
    private Button leftPickedBtn = null;
    private Button rightPickedBtn = null;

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
        MainApplication.dictionaryService.dictionary.addAll(FileWorker.readDictionary());

        for (int i=0; i<wordCount; i++){
            Button leftButton = new Button();
            Button rightButton = new Button();

            leftButton.setOnMouseClicked(this::leftBtnClicked);
            rightButton.setOnMouseClicked(this::rightBtnClicked);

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
        leftPickedBtn = null;
        rightPickedBtn = null;
        for (Button button: leftButtons) if (!button.isVisible()) button.setVisible(true);
        for (Button button: rightButtons) if (!button.isVisible()) button.setVisible(true);
        rotateWords();
    }

    @FXML
    public void onDictionaryBtnClicked() {
        SceneManager.changeSceneToDictionary();
    }

    public void rotateWords(){
        try {
            if (MainApplication.dictionaryService.dictionary.size() < wordCount) throw new NotEnouthWordsException();
        } catch (NotEnouthWordsException e) {
            for (Button leftBtn: leftButtons) leftBtn.setText(null);
            for (Button rightBtn: rightButtons) rightBtn.setText(null);
            GlobalExceptionHandler.handleNotEnouthWords();
            return;
        }

        List<Word> randomWordsPickSet = MainApplication.dictionaryService.dictionary.stream()
                .collect(Collectors.collectingAndThen(Collectors.toList(), collected -> {
                    Collections.shuffle(collected);
                    return collected;
                }));
        List<Integer> randomLeftButtonPickSet = new ArrayList<>(IntStream.range(0, wordCount).boxed().toList());
        List<Integer> randomRightButtonPickSet = new ArrayList<>(IntStream.range(0, wordCount).boxed().toList());
        Collections.shuffle(randomWordsPickSet);
        Collections.shuffle(randomLeftButtonPickSet);
        Collections.shuffle(randomRightButtonPickSet);

        for(int i=0; i<wordCount; i++){
            leftButtons.get(randomLeftButtonPickSet.get(i)).setText(randomWordsPickSet.get(i).getEng());
            rightButtons.get(randomRightButtonPickSet.get(i)).setText(randomWordsPickSet.get(i).getRu());
        }
    }

    private void leftBtnClicked(MouseEvent mouseEvent) {
        if (leftPickedBtn != null) leftPickedBtn.getStyleClass().remove(ACTIVE_BUTTON_STYLE_NAME);
        leftPickedBtn = (Button) mouseEvent.getSource();
        leftPickedBtn.getStyleClass().add(ACTIVE_BUTTON_STYLE_NAME);

        if (rightPickedBtn != null){
            if (MainApplication.dictionaryService.matchEngToRu(leftPickedBtn.getText(), rightPickedBtn.getText())){
                correctMatch();
            }
            else {
                rightPickedBtn.getStyleClass().remove(ACTIVE_BUTTON_STYLE_NAME);
                rightPickedBtn = null;
            }
        }
    }

    private void rightBtnClicked(MouseEvent mouseEvent) {
        if (rightPickedBtn != null) rightPickedBtn.getStyleClass().remove(ACTIVE_BUTTON_STYLE_NAME);
        rightPickedBtn = (Button) mouseEvent.getSource();
        rightPickedBtn.getStyleClass().add(ACTIVE_BUTTON_STYLE_NAME);

        if (leftPickedBtn != null){
            if (MainApplication.dictionaryService.matchEngToRu(leftPickedBtn.getText(), rightPickedBtn.getText())){
                correctMatch();
            }
            else {
                leftPickedBtn.getStyleClass().remove(ACTIVE_BUTTON_STYLE_NAME);
                leftPickedBtn = null;
            }
        }
    }

    private void correctMatch(){
        leftPickedBtn.setVisible(false);
        leftPickedBtn.getStyleClass().remove(ACTIVE_BUTTON_STYLE_NAME);
        rightPickedBtn.setVisible(false);
        rightPickedBtn.getStyleClass().remove(ACTIVE_BUTTON_STYLE_NAME);
    }
}