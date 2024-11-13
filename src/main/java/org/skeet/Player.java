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
 * Class: Player
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet;
import java.util.*;

public class Player {
    public String name;
    public int ammoLeft;

    public Player(String name) {
        this.name = name;
    }
    public String getName() {
        // todo
        return name;
    }
    public void shoot() {
        ammoLeft -= 1;
        // todo
    }
}