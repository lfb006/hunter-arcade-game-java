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
 * Description:
 *
 * ****************************************
 */
package org.skeet.EntityFolder;

import org.skeet.Entity;
import org.skeet.EntityType;

public class Eagle extends Entity {

    private final EntityType type;

    public Eagle(int posX, int posY) {
        super(7, 1, -0.075, posX, posY, "Eagle.png");
        this.type = EntityType.EAGLE;
    }

    public EntityType getType() {
        return type;
    }

    public void updatePosition() {
        this.positionXProperty().set(this.getPositionX() + getVelocityX());
        if(this.getPositionX() > 0) {
            this.positionYProperty().set(this.getPositionY() + (getVelocityY() + Entity.GRAVITY));
            double newYVelocity = this.getVelocityY() + Entity.GRAVITY;
            this.setVelocityY(newYVelocity);
        }
    }
}