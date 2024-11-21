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
 * Class: Entity
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet;

public abstract class Entity {
    public int point;
    public double speed;
    public boolean isHit;

    public abstract void hasBeenHit();

}