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

public class BlueSkeet extends Entity {

    private final EntityType type;

    public BlueSkeet(int posX, int posY) {
        super(1, 0.5, -0.01, posX, posY, "Skeet 1.png");
        this.type = EntityType.BLUE_SKEET;
    }

    @Override
    public EntityType getType() {
        return this.type;
    }

    @Override
    public void updatePosition() {
        this.positionXProperty().set(this.getPositionX() + this.getVelocityX());
        if(this.getPositionX() > 0) {
            this.positionYProperty().set(this.getPositionY() + (this.getVelocityY() + Entity.GRAVITY));
            double newYVelocity = this.getVelocityY() + Entity.GRAVITY;
            this.setVelocityY(newYVelocity);
        }
    }
}