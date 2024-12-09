/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Luis Barrios
 * Section: 02 / 61
 * Date: 11/11/2024
 * Time: 1:16 PM
 *
 * Project: csci205_final_project
 * Package: org.skeet
 * Class: GameManager
 *
 * Description: Class that manages several aspects of the game, such as the score entities and who the player is.
 *
 * ****************************************
 */
package org.skeet;

import javafx.beans.property.Property;
import javafx.beans.property.SimpleIntegerProperty;

import java.util.ArrayList;

/**
 * Encapsulates the data of the current game and controls the game flow.
 */
public class GameManager {

    /** The property that stores the current score of the game. */
    private SimpleIntegerProperty scoreProperty;

    /** The player who is currently playing the game. */
    private Player player;

    /** All the entities that are currently in the game. */
    private ArrayList<Entity> entities;

    public GameManager() {
        this.scoreProperty = new SimpleIntegerProperty(0);
    }

    public void setScore(int score) {
    }

    /**
     * Get the list of entities.
     *
     * @return the array list of entities.
     */
    public ArrayList<Entity> getEntities() {
        return entities;
    }

    /**
     * Get the value of the score property.
     *
     * @return an integer of the score.
     */
    public int getScoreProperty() {
        return scoreProperty.get();
    }

    /**
     * Get the property of the score.
     *
     * @return the score Property.
     */
    public SimpleIntegerProperty scorePropertyProperty() {
        return scoreProperty;
    }

    /**
     * Increase the score by one.
     */
    public void incrementScore() {
        int newScore = this.scoreProperty.get() + 1;
        this.scoreProperty.set(newScore);
    }

    // Switch to end scene when the game is over
//    int finalScore = gameManager.getScoreProperty();
//    Stage currentStage = (Stage) someNode.getScene().getWindow();
//    switchToEndScene(currentStage, finalScore);


}