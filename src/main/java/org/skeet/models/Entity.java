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
package org.skeet.models;

import javafx.beans.property.SimpleDoubleProperty;

/**
 * An abstract class representing an entity that can be shot.
 *
 * @author Alex Searle
 */
public abstract class Entity {

    /** The force of gravity for all objects */
    protected static final double GRAVITY = 0.0001;

    /** The number of points the player gets for shooting the entity */
    private int points;

    /** The x velocity of the entity */
    private double velocityX;

    /** The y velocity of the entity */
    private double velocityY;

    /** The simple double property representing the x position */
    private SimpleDoubleProperty positionX;

    /** The simple double property representing the y position */
    private SimpleDoubleProperty positionY;

    /** Boolean property representing if the entity has been hit */
    private boolean isHit;

    /** The name of the file that contains the image for this entity */
    private String imageName;


    public Entity(int points, double velocityX, double velocityY, int positionX, int positionY, String imageName) {
        this.points = points;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.positionX = new SimpleDoubleProperty(positionX);
        this.positionY = new SimpleDoubleProperty(positionY);
        this.isHit = false;
        this.imageName = imageName;
    }

    public abstract EntityType getType();

    /**
     * Update the current position of the entity
     */
    public abstract void updatePosition();

    public double getPositionX() {
        return positionX.get();
    }

    public SimpleDoubleProperty positionXProperty() {
        return positionX;
    }

    public double getPositionY() {
        return positionY.get();
    }

    public SimpleDoubleProperty positionYProperty() {
        return positionY;
    }

    public void hasBeenHit(){
        this.isHit = true;
    }

    public int getPoints() {
        return points;
    }

    public double getVelocityX() {
        return velocityX;
    }

    public double getVelocityY() {
        return velocityY;
    }

    public boolean isHit() {
        return isHit;
    }

    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }

    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }

    public String getImageName() {
        return imageName;
    }
}