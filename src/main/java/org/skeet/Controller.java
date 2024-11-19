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


/**
 * A class the makes sure that the model and the views data are in sync.
 * and handles any events in the view and updates model and view.
 */
public class Controller {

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
    }

    /**
     * Set up the bindings for the game.
     */
    public void initBindings() {
        // TODO
        // Used this to help for the line below: https://stackoverflow.com/questions/33146167/javafx-binding-label-with-int-value
        theView.getLabelScore().textProperty().bind(this.theModel.scorePropertyProperty().asString());
    }
}