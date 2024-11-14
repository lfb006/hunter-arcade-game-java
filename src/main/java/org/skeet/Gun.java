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
 * Description:
 *
 * ****************************************
 */
package org.skeet;

abstract class Gun {
    private final int MAGAZINECAP;
    private double reloadTime;
    private static int ammoLeftInChamber;
    private double timeBetweenShots;

    /**
     * Constructor for gun.
     *
     * @param magazinecap maximum amount of ammo allowed in the gun's chamber
     * @param timeBetweenShots amount of time between shots
     * @param reloadTime amount of time it takes to reload
     * @param ammoLeftInChamber amount of ammo left in the gun's chamber
     */
    public Gun(int magazinecap, double timeBetweenShots, double reloadTime, int ammoLeftInChamber) {
        this.MAGAZINECAP = magazinecap;
        this.timeBetweenShots = timeBetweenShots;
        this.reloadTime = reloadTime;
        this.ammoLeftInChamber = ammoLeftInChamber;
    }

    /**
     * Gun fires amd looses ammo.
     */
    public void fire(){
        this.ammoLeftInChamber --;
    }

    /**
     * Checks if the gun is able to shoot.
     *
     * @param gun the gun that it is checking
     * @return
     */
    public boolean canShoot(Gun gun){

        return false;
    }

    /** Getters and setters for various attributes */
    public int getMagazineCap() {return MAGAZINECAP;}
    public double getReloadTime() {return reloadTime;}
    public void setReloadTime(double reloadTime) {this.reloadTime = reloadTime;}
    public int getAmmoLeftInChamber() {return ammoLeftInChamber;}
    public void setAmmoLeftInChamber(int ammoLeftInChamber) {this.ammoLeftInChamber = ammoLeftInChamber;}
    public double getTimeBetweenShots() {return timeBetweenShots;}
    public void setTimeBetweenShots(double timeBetweenShots) {this.timeBetweenShots = timeBetweenShots;}
}