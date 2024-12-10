/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Andrew Tandler
 * Section: YOUR SECTION
 * Date: 11/15/24
 * Time: 10:17 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet.EntityFolder
 * Class: Eagle
 *
 * Description: Class that represents deer within the game,
 * and extends Entity.
 *
 * ****************************************
 */

package org.skeet.models;

/**
 * Encapsulates an eagle in the game.
 */
public class Eagle extends Entity {

    /** Points for an eagle. */
    private static final int POINTS = 7;

    /** The starting x velocity for an eagle. */
    private static final int VELOCITY_X = 1;

    /** The starting y velocity for an eagle */
    private static final double VELOCITY_Y = -0.075;

    /** The image name for an eagle. */
    private static final String IMAGE = "Eagle.png";

    /** The entity type for an eagle. */
    private final EntityType type;

    public Eagle(int posX, int posY) {
        super(POINTS, VELOCITY_X, VELOCITY_Y, posX, posY, IMAGE);
        this.type = EntityType.EAGLE;
    }

    public EntityType getType() {
        return type;
    }

    /**
     * Updates the position of an eagle.
     */
    public void updatePosition() {
        this.positionXaxisProperty().set(this.getPositionX() + getVelocityX());

        // Make sure that the skeet doesn't start dropping until it is in frame
        if (this.getPositionX() > 0) {
            this.positionYaxisProperty().set(this.getPositionY()
                    + (getVelocityY() + Entity.GRAVITY));
            double newYaxisVelocity = this.getVelocityY() + Entity.GRAVITY;
            this.setVelocityY(newYaxisVelocity);
        }
    }
}