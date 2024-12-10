/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Andrew Tandler
 * Section: YOUR SECTION
 * Date: 11/15/24
 * Time: 10:12 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet
 * Class: RedSkeet
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet.EntityFolder;

import org.skeet.Entity;
import org.skeet.EntityType;

/**
 * Encapsulates a red skeet in our game.
 */
public class RedSkeet extends Entity {

    /** Points for a red skeet. */
    private static final int POINTS = 2;

    /** The starting x velocity for a red skeet. */
    private static final double VELOCITY_X = 0.7;

    /** The starting y velocity for a red skeet. */
    private static final double VELOCITY_Y = -0.02;

    /** The image name for a red skeet. */
    private static final String IMAGE = "Red_Skeet.png";

    /** The entity type for a red skeet. */
    private final EntityType type;

    public RedSkeet(int posX, int posY) {
        super(POINTS, VELOCITY_X, VELOCITY_Y, posX, posY, IMAGE);
        this.type = EntityType.RED_SKEET;
    }

    @Override
    public EntityType getType() {
        return type;
    }

    /**
     * Updates the position of the red skeet.
     */
    @Override
    public void updatePosition() {
        this.positionXProperty().set(this.getPositionX() + this.getVelocityX());

        // Make sure that the skeet doesn't start dropping until it is in frame
        if(this.getPositionX() > 0) {
            this.positionYProperty().set(this.getPositionY() + (this.getVelocityY() + Entity.GRAVITY));
            double newYVelocity = this.getVelocityY() + Entity.GRAVITY;
            this.setVelocityY(newYVelocity);
        }
    }
}