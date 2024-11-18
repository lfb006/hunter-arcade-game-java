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

import java.util.ArrayList;

public class GameManager {

    private int score;

    private Player player;

    private ArrayList<Entity> entities;

    public GameManager() {
        this.score = 0;
    }
    public int getScore() {
        return score;
    }

    public void setScore(int score) {
    }

    public ArrayList<Entity> getEntities() {
        return entities;
    }

}