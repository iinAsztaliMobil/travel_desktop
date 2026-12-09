package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DialogPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;



public class AttractionController {

    List<Attraction> attractionsList;

    @FXML private Button addButton;
    @FXML private Button modifyButton;

    @FXML private TableView<Attraction> attractionTable;
    @FXML private TableColumn<Attraction, String> idCol;
    @FXML private TableColumn<Attraction, String> countryCol;
    @FXML private TableColumn<Attraction, String> cityCol;
    @FXML private TableColumn<Attraction, String> attractionCol;
    @FXML private TableColumn<Attraction, String> categoryCol;

    @FXML
    public void initialize() {
       initCols();
       startLoad();
    }

    private void initCols() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        countryCol.setCellValueFactory(new PropertyValueFactory<>("country"));
        cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
        attractionCol.setCellValueFactory(new PropertyValueFactory<>("attraction"));
        categoryCol.setCellValueFactory((new PropertyValueFactory<>("categoryId")));
    }

    void startLoad(){
        AttractionRepository repo = new AttractionRepository();
        attractionsList = repo.getAll();
        attractionTable.getItems().addAll(attractionsList);
    }

    @FXML
    private void onClickAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(addButton.getScene().getWindow());
        alert.setTitle("Névjegy");
        alert.setHeaderText("Travel attractions");
        alert.setContentText("Verzió: 1.0\nSzerző: Kala\nLicence: MIT\nSZ-II-N\n2026-12-09");
        alert.setGraphic(null); 

        DialogPane pane = alert.getDialogPane();
        pane.getStylesheets().add(
                getClass().getResource("/com/example/attractions.css").toExternalForm());
        pane.getStyleClass().add("pink-dialog");

        alert.showAndWait();
    }
        

    @FXML
    private void onModify() {
        Attraction selected = attractionTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        
    }
}
