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
 * Description:
 *
 * ****************************************
 */
package org.skeet.EntityFolder;

import org.skeet.Entity;
import org.skeet.EntityType;

public class Deer extends Entity {

    private final EntityType type;
    public Deer(int posX, int posY) {
        super(5, 0.7, 0, posX, posY, "Deer 1.png");
        this.type = EntityType.DEER;
    }

    @Override
   public EntityType getType() {
        return type;
   }

   @Override
   public void updatePosition() {
       this.positionXProperty().set(this.getPositionX() + this.getVelocityX());
   }
}