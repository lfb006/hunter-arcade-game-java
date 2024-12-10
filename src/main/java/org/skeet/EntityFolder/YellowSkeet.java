/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Andrew Tandler
 * Section: YOUR SECTION
 * Date: 11/15/24
 * Time: 10:15 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet.EntityFolder
 * Class: YellowSkeet
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet.EntityFolder;

import org.skeet.Entity;
import org.skeet.EntityType;

/**
 * A class encapsulating a yellow skeet in our game
 *
 * @author Alex Searle
 */
public class YellowSkeet extends Entity {

    /** Points for a yellow skeet */
    private static final int POINTS = 3;

    /** Starting x velocity for a yellow skeet */
    private static final double VELOCITY_X = 0.6;

    /** Starting y velocity for a yellow skeet */
    private static final double VELOCITY_Y = -0.03;

    /** Image name for a yellow skeet */
    private static final String IMAGE = "Yellow_Skeet.png";

    /** Entity type for a yellow skeet */
    private final EntityType type;

    public YellowSkeet(int posX, int posY) {
        super(POINTS, VELOCITY_X, VELOCITY_Y, posX, posY, IMAGE);
        this.type = EntityType.YELLOW_SKEET;
    }

    @Override
    public EntityType getType() {
        return type;
    }

    /**
     * Update the position for the yellow skeet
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