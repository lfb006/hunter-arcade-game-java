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

class BlueSkeet extends Entity {
    public BlueSkeet() {
        this.point = 1;
        this.speed = 1;
        this.isHit = false;
    }

    @Override
    public void hasBeenHit() {
        this.isHit = true;
    }
}