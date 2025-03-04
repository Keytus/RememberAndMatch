package com.app.rememberandmatch.controller;

import com.app.rememberandmatch.MainApplication;
import com.app.rememberandmatch.model.Word;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.MapValueFactory;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Map;
import java.util.Set;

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
        selectionModel.selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            selectedWord = newValue;
        });

        wordObservableList.addAll(MainApplication.dictionaryService.dictionary);

        engColumn.setCellValueFactory(new PropertyValueFactory<>("eng"));
        ruColumn.setCellValueFactory(new PropertyValueFactory<>("ru"));

        dictionaryTable.setItems(wordObservableList);
    }

    @FXML
    public void onBackBtnClicked() {
        MainApplication.sceneManager.changeSceneToMain();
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

        engField.setText("");
        ruField.setText("");
    }

    @FXML
    public void onConfirmBtnClicked() {

        if (!engField.getText().equals("") && !ruField.getText().equals("")) {
            Word word = Word.builder()
                    .eng(engField.getText())
                    .ru(ruField.getText())
                    .build();
            MainApplication.dictionaryService.dictionary.add(word);
            wordObservableList.add(word);

            addGroup.setVisible(false);
            mainGroup.setDisable(false);

            engField.setText("");
            ruField.setText("");
        }
        else throw new RuntimeException("Empty field/fields");
    }
}
