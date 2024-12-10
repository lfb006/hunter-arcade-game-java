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
 * Description: Class that manages several aspects of the game,
 * such as the score entities and who the player is.
 *
 * ****************************************
 */

package org.skeet.models;

import java.util.ArrayList;
import java.util.Random;
import javafx.beans.property.SimpleIntegerProperty;


/**
 * Encapsulates the data of the current game and controls the game flow.
 *
 * @author Alex Searle
 */
public class GameManager {

    /** The number of Entities in the game */
    private final int NUM_ENTITIES = 50;

    /** The property that stores the current score of the game. */
    private SimpleIntegerProperty scoreProperty;

    /** The player who is currently playing the game. */
    private Player player;

    /** All the entities that are currently in the game. */
    private ArrayList<Entity> entities;

    /**
     * Initialize the game manager with a score of zero and an empty list of entities
     * then populate the entities.
     */
    public GameManager() {
        this.scoreProperty = new SimpleIntegerProperty(0);
        entities = new ArrayList<>();
        initEntities();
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

    public int getScore() {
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
    public void updateScore(int score) {
        if (score > 0) {
            int newScore = this.scoreProperty.get() + score;
            this.scoreProperty.set(newScore);
        }
    }

    /**
     * Randomly create all the entities in the game.
     */
    public void initEntities() {
        Random rand = new Random();
        // Random create NUM_ENTITIES entities and add them to the entities array list
        for (int i = 0; i < NUM_ENTITIES; i++) {
            int entity = rand.nextInt(5);

            // Generate a random starting position for the entity
            int posX = rand.nextInt(-100 * i - 1, -50 * i);
            int posY = rand.nextInt(300, 1000);
            switch (entity) {
              case 0:
                  entities.add(new BlueSkeet(posX, posY));
                  break;
              case 1:
                  entities.add(new RedSkeet(posX, posY));
                  break;
              case 2:
                  entities.add(new YellowSkeet(posX, posY));
                  break;
              case 3:
                  entities.add(new Deer(posX, posY));
                  break;
              case 4:
                  entities.add(new Eagle(posX, posY));
                  break;
              default:
                  break;
            }
        }
    }
}