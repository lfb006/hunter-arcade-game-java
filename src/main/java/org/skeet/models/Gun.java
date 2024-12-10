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
 * Class: Gun
 *
 * Description: Gun class that contains methods and attributes
 * for the gun that will be shooting during the game.
 *
 * ****************************************
 */

package org.skeet.models;

abstract class Gun {
    /** Initialize attributes */
    private final int Magazine_Cap;
    private double reloadTime;
    private int ammoLeftInChamber;
    private double timeBetweenShots;

    /**
     * Constructor for gun.
     *
     * @param magazinecap maximum amount of ammo allowed in the gun's chamber
     * @param timeBetweenShots amount of time between shots
     * @param reloadTime amount of time it takes to reload
     * @param ammoLeftInChamber amount of ammo left in the gun's chamber
     *
     * @author - Luis Barrios.
     */
    public Gun(int magazinecap, double timeBetweenShots,
               double reloadTime, int ammoLeftInChamber) {
        this.Magazine_Cap = magazinecap;
        this.timeBetweenShots = timeBetweenShots;
        this.reloadTime = reloadTime;
        this.ammoLeftInChamber = ammoLeftInChamber;
    }

    /**
     * Gun fires amd looses ammo.
     *
     * @author - Luis Barrios.
     */
    public void fire() {
        this.ammoLeftInChamber --;
    }

    /**
     * Method to check if gun can shoot.
     *
     * @return true if gun can shoot, false if not.
     *
     * @author - Luis Barrios.
     */
    public boolean canShoot() {
        return ammoLeftInChamber > 0;
    }

    /**
     * Method to reload gun.
     */
    public void reload() {
        ammoLeftInChamber = Magazine_Cap;
    }

    /** Getters and setters for various attributes
     *
     * @author - Luis Barrios.
     */
    public int getMagazineCap() {
        return Magazine_Cap;
    }

    public double getReloadTime() {
        return reloadTime;
    }

    public void setReloadTime(double reloadTime) {
        this.reloadTime = reloadTime;
    }

    public int getAmmoLeftInChamber() {
        return ammoLeftInChamber;
    }

    public void setAmmoLeftInChamber(int ammoLeftInChamber) {
        this.ammoLeftInChamber = ammoLeftInChamber;
    }

    public double getTimeBetweenShots() {
        return timeBetweenShots;
    }

    public void setTimeBetweenShots(double timeBetweenShots) {
        this.timeBetweenShots = timeBetweenShots;
    }
}