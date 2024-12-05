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
package org.skeet;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class Entity {

    protected static final double GRAVITY = 0.0001;

    private int points;

    private double velocityX;

    private double velocityY;

    private SimpleDoubleProperty positionX;

    private SimpleDoubleProperty positionY;

    private boolean isHit;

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