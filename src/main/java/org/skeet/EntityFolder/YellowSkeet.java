/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Andrew Tandler
 * Section: YOUR SECTION
 * Date: 11/15/24
 * Time: 10:15 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet.EntityFolder
 * Class: YellowSkeet
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet.EntityFolder;

import org.skeet.Entity;

class YellowSkeet extends Entity {
    public YellowSkeet() {
        this.point = 3;
        this.speed = 3;
        this.isHit = false;
    }

    public void hasBeenHit() {
        this.isHit = true;
    }
}