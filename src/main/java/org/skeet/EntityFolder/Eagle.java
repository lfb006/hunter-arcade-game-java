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

class Eagle extends Entity {
    public Eagle() {
        this.point = 7;
        this.speed = 6;
        this.isHit = false;
    }

    public void hasBeenHit() {
        this.isHit = true;
    }
}