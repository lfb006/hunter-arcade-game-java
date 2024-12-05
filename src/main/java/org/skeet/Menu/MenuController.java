/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jameson McParland
 * Section: 9 --> 9:50
 * Date: 12/2/2024
 * Time: 10:32 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet.Menu
 * Class: MenuController
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet.Menu;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.skeet.GameManager;
import org.skeet.GameView;

public class MenuController {
    private Stage stage;
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnPlay;

    @FXML
    void initialize() {
        assert btnPlay != null : "fx:id=\"btnPlay\" was not injected: check your FXML file 'menu.fxml'.";

    }

    @FXML
    private Button playButton;



    @FXML
    private void handlePlayButton() {
        GameManager gameManager = new GameManager();
        GameView gameView = new GameView(gameManager);
        Scene gameScene = new Scene(gameView.getRoot());

        Stage stage = (Stage) playButton.getScene().getWindow();
        stage.setScene(gameScene);
    }

}