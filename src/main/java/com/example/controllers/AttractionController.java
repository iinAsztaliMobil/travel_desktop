package com.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class AttractionController {

    @FXML
    private Button addButton;

    @FXML
    private TableColumn<?, ?> attractionCol;

    @FXML
    private TableView<?> attractionTable;

    @FXML
    private TableColumn<?, ?> categoryCol;

    @FXML
    private TableColumn<?, ?> cityCol;

    @FXML
    private TableColumn<?, ?> countryCol;

    @FXML
    private Button modifyButton;

}
