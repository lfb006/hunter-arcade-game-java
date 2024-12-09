/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Luis Barrios
 * Section: 02 / 61
 * Date: 11/11/2024
 * Time: 1:17 PM
 *
 * Project: csci205_final_project
 * Package: org.skeet
 * Class: Controller
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.skeet.End.EndController;

import java.io.IOException;

/**
 * A class the makes sure that the model and the views data are in sync
 * and handles any events in the view and updates model and view.
 */
public class Controller {
    private Stage stage;
    /** The GameManger object that holds all the data about the current game. */
    private GameManager theModel;

    /** The view that is displayed to the user playing the game. */
    private GameView theView;

    public Controller(GameManager theModel, GameView theView) {
        this.theModel = theModel;
        this.theView = theView;

        initEventHandlers();
        initBindings();
    }

    /**
     * Set up the event handlers for the game.
     */
    public void initEventHandlers() {
        // todo
        // When the mouse is moved move the bullseye pane containing the cursor image with it to make it seam
        // like a cursor
        this.theView.getRoot().setOnMouseMoved( event -> {
            this.theView.getBullseyePane().relocate(event.getX() - 50, event.getY() - 50);
        });

        // Hide the scope when the cursor leaves the screen
        this.theView.getRoot().setOnMouseExited( event -> {
            this.theView.getBullseyePane().setPrefSize(0, 0);
        });

        // Show the scope when the cursor enters the screen
        this.theView.getRoot().setOnMouseEntered(event -> {
            this.theView.getBullseyePane().setPrefSize(100, 100);
        });

        this.theView.getRoot().setOnMouseDragged(this.theView.getRoot().getOnMouseMoved());
    }

    /**
     * Set up the bindings for the game.
     */
    public void initBindings() {
        // TODO
        // Used this to help for the line below: https://stackoverflow.com/questions/33146167/javafx-binding-label-with-int-value
        theView.getLabelScore().textProperty().bind(this.theModel.scorePropertyProperty().asString());
    }
    private void switchToEndScene(Stage stage, int score) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Views/end.fxml"));
            Parent root = loader.load();
            EndController endController = loader.getController();
            endController.setScore(score);
            Scene endScene = new Scene(root);
            stage.setScene(endScene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}