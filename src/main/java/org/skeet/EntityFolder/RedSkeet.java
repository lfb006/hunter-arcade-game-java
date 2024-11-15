/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Andrew Tandler
 * Section: YOUR SECTION
 * Date: 11/15/24
 * Time: 10:12 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet
 * Class: RedSkeet
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet.EntityFolder;

import org.skeet.Entity;

class RedSkeet extends Entity {
    public RedSkeet() {
        this.point = 2;
        this.speed = 2;
        this.isHit = false;
    }

    @Override
    public void hasBeenHit() {
        this.isHit = true;
    }
}