/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jameson McParland
 * Section: 9 --> 9:50
 * Date: 11/11/2024
 * Time: 10:22 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet
 * Class: attributes
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet;

public class attributes {
    private int ammo;
    private int score;
    private int clay;

    public attributes(int ammo, int score, int clay) {
        this.ammo = ammo;
        this.score = score;
        this.clay = clay;
    }
    public int getAmmo() {
        return ammo;
    }
    public void setAmmo(int ammo) {
        this.ammo = ammo;
    }
    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public int getClay() {
        return clay;
    }
    public void setClay(int clay) {
        this.clay = clay;
    }
    public void shotFired(int ammo) {
        this.ammo--;
    }
    public void clayHit(int clay) {
        this.clay++;
    }
    public void raiseScore(int score) {
        this.score += 1;
    }
}
