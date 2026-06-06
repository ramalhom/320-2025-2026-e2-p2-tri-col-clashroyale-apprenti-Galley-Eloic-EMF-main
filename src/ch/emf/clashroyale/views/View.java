package ch.emf.clashroyale.views;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import ch.emf.clashroyale.models.Rarete;
import ch.emf.clashroyale.ctrl.IControllerForView;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class View implements IViewForController, Initializable {

    private IControllerForView controller;

    @FXML
    private Button btnImporter;

    @FXML
    private Button btnIndexer;

    @FXML
    private Button btnRapido1;

    @FXML
    private Button btnRapido2;

    @FXML
    private Button btnRapido3;

    @FXML
    private Button btnRapido4;

    @FXML
    private Button btnRapido5;

    @FXML
    private ComboBox<Rarete> cbxRapido4;

    @FXML
    private ProgressIndicator piImportation;

    @FXML
    private TextArea txtAreaRapports;

    public View(IControllerForView controller) {
        this.controller = controller;
    }

    @Override
    public void start() {
        Platform.startup(() -> {
            try {
                Stage mainStage = new Stage();
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("View.fxml"));
                fxmlLoader.setControllerFactory(type -> {
                    return this;
                });
                Parent root = (Parent) fxmlLoader.load();
                Scene principalScene = new Scene(root);
                mainStage.setScene(principalScene);
                mainStage.setTitle("Clash Royale - Base de données des cartes");
                mainStage.show();
            } catch (IOException ex) {
                ex.printStackTrace();
                Platform.exit();
            }
        });
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

    public void resetMessageArea() {
        txtAreaRapports.clear();
    }

    @Override
    public void messageInfo(String message) {
        txtAreaRapports.appendText(message);

        txtAreaRapports.appendText("\n");
    }

    @FXML
    void importer(ActionEvent event) {
        controller.importerCartes();
        btnIndexer.setDisable(false);
    }

    @FXML
    void indexer(ActionEvent event) {
        controller.indexerCartes();
        btnRapido1.setDisable(false);
        btnRapido2.setDisable(false);
        btnRapido3.setDisable(false);
        btnRapido4.setDisable(false);
        btnRapido5.setDisable(false);
        cbxRapido4.setDisable(false);
        cbxRapido4.getItems().clear();
        cbxRapido4.getItems().addAll(controller.getListRarete());
        cbxRapido4.getSelectionModel().selectFirst();
    }

    @FXML
    void onRapido1(ActionEvent event) {
        controller.rapido1();
    }

    @FXML
    void onRapido2(ActionEvent event) {
        controller.rapido2();
    }

    @FXML
    void onRapido3(ActionEvent event) {
        controller.rapido3();
    }

    @FXML
    void onRapido4(ActionEvent event) {
        controller.rapido4(cbxRapido4.getSelectionModel().getSelectedItem());
    }

    @FXML
    void onRapido5(ActionEvent event) {
        controller.rapido5();
    }
}
