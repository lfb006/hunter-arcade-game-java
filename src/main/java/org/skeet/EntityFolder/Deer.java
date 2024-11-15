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

class Deer extends Entity {
    public Deer() {
        this.point = 5;
        this.speed = 5;
        this.isHit = false;
    }

    public void hasBeenHit() {
        this.isHit = true;
    }
}