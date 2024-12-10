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

package org.skeet.controllers;

import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.skeet.GameView;
import org.skeet.models.Entity;
import org.skeet.models.GameManager;

/**
 * A class the makes sure that the model and the views data are in sync
 * and handles any events in the view and updates model and view.
 *
 * @author Alex Searle
 */
public class GameController {
    private Stage stage;
    /** The GameManger object that holds all the data about the current game. */
    private GameManager theModel;

    /** The view that is displayed to the user playing the game. */
    private GameView theView;

    /**
     * Constructor for the GameController class.
     *
     * @param theModel The GameManger object that holds all the data about the current game.
     * @param theView The view that is displayed to the user playing the game.
     *
     * @author Alex Searle
     */
    public GameController(GameManager theModel, GameView theView) {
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
        // When the mouse is moved move the bullseye pane containing the cursor
        // image with it to make it seam
        // like a cursor
        this.theView.getRoot().setOnMouseMoved(event -> {
            this.theView.getBullseyePane().relocate(event.getX() - 50, event.getY() - 50);
        });

        // Hide the scope when the cursor leaves the screen
        this.theView.getRoot().setOnMouseExited(event -> {
            this.theView.getBullseyePane().setPrefSize(0, 0);
        });

        // Show the scope when the cursor enters the screen
        this.theView.getRoot().setOnMouseEntered(event -> {
            this.theView.getBullseyePane().setPrefSize(100, 100);
        });

        // Continue to move the cursor even if it is dragged
        this.theView.getRoot().setOnMouseDragged(this.theView.getRoot().getOnMouseMoved());

        // Set up the event handler for one of the entities is shot
        for (int i = 0; i < theView.getEntities().size(); i++) {
            Label skeetView =  theView.getEntities().get(i);
            skeetView.setOnMouseClicked(event -> {
                int indexOfSkeet = theView.getEntities().indexOf(skeetView);
                Entity skeetModel = theModel.getEntities().get(indexOfSkeet);
                // Label skeetLabel = theView.getEntities().get(indexOfSkeet);
                if (skeetModel.isHit() == false) {
                    theModel.updateScore(skeetModel.getPoints());
                    skeetModel.hasBeenHit();
                }
                theView.getEntities().remove(indexOfSkeet);
                theModel.getEntities().remove(indexOfSkeet);
                Label skeetLabel = theView.getEntities().get(indexOfSkeet);
                theView.getRoot().getChildren().remove(skeetLabel);
            });
        }

    }

    /**
     * Set up the bindings for the game.
     */
    public void initBindings() {
        // TODO
        // Used this to help for the line below:
        // https://stackoverflow.com/questions/33146167/javafx-binding-label-with-int-value
        theView.getLabelScore().textProperty().bind(this.theModel.scorePropertyProperty()
                .asString());

        // Set up the bindings for the location of the entities so that they move across the scene
        for (int i = 0; i < theModel.getEntities().size(); i++) {
            Label skeetView = theView.getEntities().get(i);
            Entity skeetModel = theModel.getEntities().get(i);
            skeetView.layoutXProperty().bind(skeetModel.positionXaxisProperty());
            skeetView.layoutYProperty().bind(skeetModel.positionYaxisProperty());
        }
    }
}