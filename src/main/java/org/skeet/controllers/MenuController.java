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

package org.skeet.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.skeet.GameView;
import org.skeet.models.GameManager;

/**
 * Controller class for the game's main menu screen.
 * Handles user interaction on the menu, including starting the game.
 *
 * @author Jameson McParland
 */
public class MenuController {

    private Stage stage;

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnPlay;

    /**
     * Initializes the controller after the FXML file has been loaded.
     * Ensures that all required FXML components are properly injected.
     *
     * @author Jameson McParland
     */
    @FXML
    void initialize() {
        assert btnPlay != null : "fx:id=\"btnPlay\" was not injected: check your"
                + " FXML file 'menu.fxml'.";
    }

    /**
     * Handles the "Play" button click event.
     * Starts the game by initializing a new `GameManager` and `GameView`,
     * setting up the game scene, and applying CSS styling to the game view.
     *
     * @author Jameson McParland
     */
    @FXML
    private void handlePlayButton() {
        // Get the current stage
        Stage primaryStage = (Stage) btnPlay.getScene().getWindow();

        // Create the game manager and view
        GameManager gameManager = new GameManager();
        GameView gameView = new GameView(gameManager);

        // Set up the game scene
        Scene gameScene = new Scene(gameView.getRoot());
        primaryStage.setTitle("SKEET");
        primaryStage.setResizable(false);
        primaryStage.setScene(gameScene);
        primaryStage.setHeight(1024);
        primaryStage.setWidth(1792);

        // Apply CSS styling
        gameView.getRoot().getStyleClass().add("root");
        gameView.getBullseyePane().getStyleClass().add("bullseye");
        gameScene.getStylesheets().add(getClass().getResource("/GameView.css").toExternalForm());

        // Display the stage with the new scene
        primaryStage.show();

        // Set the stage scene (this is redundant and could be removed)
        stage.setScene(gameScene);
    }
}
