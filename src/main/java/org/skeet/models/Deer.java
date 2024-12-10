/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Andrew Tandler
 * Section: YOUR SECTION
 * Date: 11/15/24
 * Time: 10:16 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet.EntityFolder
 * Class: Deer
 *
 * Description: Class that represents deer within the game,
 * and extends Entity.
 *
 * ****************************************
 */

package org.skeet.models;

/**
 * Class that represents deer within the game.
 *
 * @author - Alex Searle
 */
public class Deer extends Entity {

    /** Points for a deer. */
    private static final int POINTS = 5;

    /** Starting x velocity for a deer. */
    private static final double VELOCITY_X = 0.7;

    /** Starting y velocity for a deer. */
    private static final int VELOCITY_Y = 0;

    /** The image name for a deer. */
    private static final String IMAGE = "Deer 1.png";

    /** The entity type for a deer. */
    private final EntityType type;

    public Deer(int posX, int posY) {
        super(POINTS, VELOCITY_X, VELOCITY_Y, posX, posY, IMAGE);
        this.type = EntityType.DEER;
    }

    @Override
    public EntityType getType() {
        return type;
    }

    /**
     * Update the position of a deer.
     */
    @Override
    public void updatePosition() {
        this.positionXaxisProperty().set(this.getPositionX() + this.getVelocityX());
    }

}