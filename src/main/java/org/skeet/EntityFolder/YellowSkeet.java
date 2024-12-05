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

public class YellowSkeet extends Entity {

    private final EntityType type;

    public YellowSkeet(int posX, int posY) {
        super(3, 0.6, -0.03, posX, posY, "Skeet 1.png");
        this.type = EntityType.YELLOW_SKEET;
    }

    @Override
    public EntityType getType() {
        return type;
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