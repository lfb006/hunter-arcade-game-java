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
 * Class: Player
 *
 * Description: Player class that knows their name and ammo left in the gun's chamber.
 *
 * ****************************************
 */
package org.skeet;

/**
 * Player class that hold methods and attributes that a
 * player would know how to do, such as knowing how to
 * shoot and how much ammo is left.
 */
public class Player {
    private String name;
    private int ammoLeft;

    //New gun
    private Gun gun;

    /**
     * Constructor for Player.
     *
     * @param name the players name
     * @param ammoLeft the ammo left in chamber
     */
    public Player(String name, int ammoLeft) {
        this.name = name;
        this.ammoLeft = ammoLeft;
    }

    /**
     * Player fires the gun.
     */
    public void shoot(){
        gun.fire();
        ammoLeft --;
    }

    /** Getters and setters for attributes*/
    public String getName(){ return name;}
    public void setName(String name){ this.name = name;}
    public int getAmmoLeft(){ return ammoLeft;}
    public void setAmmoLeft(int ammoLeft) {this.ammoLeft = ammoLeft;}

}