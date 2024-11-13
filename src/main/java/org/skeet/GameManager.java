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
 * Description:
 *
 * ****************************************
 */
package org.skeet;

public class GameManager {
    private int score;
    public GameManager(int score) {
        this.score = score;
    }
    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        if (Gun.hit() == true) {
            this.score += 1;
        }
    }

}