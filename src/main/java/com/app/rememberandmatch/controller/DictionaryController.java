package com.app.rememberandmatch.controller;

import com.app.rememberandmatch.MainApplication;
import com.app.rememberandmatch.exception.DuplicatedWordException;
import com.app.rememberandmatch.exception.EmptyFieldException;
import com.app.rememberandmatch.exception.handler.GlobalExceptionHandler;
import com.app.rememberandmatch.model.Word;
import com.app.rememberandmatch.util.SceneManager;
import com.app.rememberandmatch.util.Translator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

public class DictionaryController {
    private Word selectedWord;
    private final ObservableList<Word> wordObservableList = FXCollections.observableArrayList();

    @FXML
    private Group mainGroup;

    @FXML
    private Group addGroup;

    @FXML
    private TableView<Word> dictionaryTable;

    @FXML
    private TableColumn<Word, String> engColumn;

    @FXML
    private TableColumn<Word, String> ruColumn;

    @FXML
    private TextField engField;

    @FXML
    private TextField ruField;

    @FXML
    public void initialize() {

        TableView.TableViewSelectionModel<Word> selectionModel = dictionaryTable.getSelectionModel();
        selectionModel.selectedItemProperty().addListener((observable, oldValue, newValue) -> selectedWord = newValue);

        wordObservableList.addAll(MainApplication.dictionaryService.dictionary);

        engColumn.setCellValueFactory(new PropertyValueFactory<>("eng"));
        ruColumn.setCellValueFactory(new PropertyValueFactory<>("ru"));

        dictionaryTable.setItems(wordObservableList);
    }

    @FXML
    public void onBackBtnClicked() {
        SceneManager.changeSceneToMain();
        SceneManager.mainController.rotateWords();
    }

    @FXML
    public void onAddBtnClicked() {
        addGroup.setVisible(true);
        mainGroup.setDisable(true);
    }

    @FXML
    public void onDeleteBtnClicked() {
        if (selectedWord != null){
            MainApplication.dictionaryService.dictionary.remove(selectedWord);
            wordObservableList.remove(selectedWord);
        }
    }

    @FXML
    public void onCancelBtnClicked() {
        addGroup.setVisible(false);
        mainGroup.setDisable(false);

        engField.clear();
        ruField.clear();
    }

    @FXML
    public void onConfirmBtnClicked(){
        try {
            if (!engField.getText().isEmpty() && !ruField.getText().isEmpty()) {
                Word word = Word.builder()
                        .eng(engField.getText())
                        .ru(ruField.getText())
                        .build();
                if (!MainApplication.dictionaryService.addWord(word)) throw new DuplicatedWordException();
                wordObservableList.add(word);

                addGroup.setVisible(false);
                mainGroup.setDisable(false);

                engField.setText("");
                ruField.setText("");
            }
            else throw new EmptyFieldException();
        } catch (EmptyFieldException e) {
            GlobalExceptionHandler.handleEmptyField();
        } catch (DuplicatedWordException e){
            GlobalExceptionHandler.handleDuplicatedWord();
        }
    }
    @FXML
    public void onTranslateBtnClicked() {
        if (!engField.getText().isEmpty()){
            try {
                ruField.setText(Translator.translate("en", "ru", engField.getText()));
            } catch (IOException | NoSuchAlgorithmException | KeyManagementException e) {
                GlobalExceptionHandler.handleUnexpectedException(e);
            }
        }
    }
}
