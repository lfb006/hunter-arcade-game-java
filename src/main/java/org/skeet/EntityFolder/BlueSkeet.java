/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Andrew Tandler
 * Section: YOUR SECTION
 * Date: 11/15/24
 * Time: 10:11 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet
 * Class: BlueSkeet
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet.EntityFolder;

import org.skeet.Entity;
import org.skeet.EntityType;

/**
 * Encapsulates a blue skeet in the game.
 */
public class BlueSkeet extends Entity {

    /** Points for a blue skeet. */
    private static final int POINTS = 1;

    /** The starting x velocity for a blue skeet. */
    private static final double VELOCITY_X = 0.5;

    /** The starting y velocity for a blue skeet. */
    private static final double VELOCITY_Y = -0.01;

    /** The image name for a blue skeet. */
    private static final String IMAGE = "Blue_Skeet.png";

    /** The entity type for a blue skeet. */
    private final EntityType type;

    public BlueSkeet(int posX, int posY) {
        super(POINTS, VELOCITY_X, VELOCITY_Y, posX, posY, IMAGE);
        this.type = EntityType.BLUE_SKEET;
    }

    @Override
    public EntityType getType() {
        return this.type;
    }

    /**
     * Updates the position for a blue skeet.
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