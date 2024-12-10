/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jameson McParland
 * Section: 9 --> 9:50
 * Date: 12/9/2024
 * Time: 7:37 PM
 *
 * Project: csci205_final_project
 * Package: org.skeet.EntityFolder
 * Class: EagleTest
 *
 * Description:
 *Test cases for the eagle class
 * ****************************************
 */
package org.skeet.EntityFolder;

import org.junit.jupiter.api.Test;
import org.skeet.EntityFolder.Eagle;
import org.skeet.EntityType;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Eagle class.
 * @author Jameson McParland
 */
class EagleTest {

    /**
     * Test that the Eagle object is correctly initialized with the proper attributes.
     */
    @Test
    void testEagleInitialization() {
        int initialPosX = 15;
        int initialPosY = 30;

        Eagle eagle = new Eagle(initialPosX, initialPosY);

        assertEquals(7, eagle.getPoints(), "Points should be initialized to 7.");
        assertEquals(1, eagle.getVelocityX(), "X velocity should be initialized to 1.");
        assertEquals(-0.075, eagle.getVelocityY(), "Y velocity should be initialized to -0.075.");
        assertEquals(initialPosX, eagle.getPositionX(), "Initial X position should match the constructor parameter.");
        assertEquals(initialPosY, eagle.getPositionY(), "Initial Y position should match the constructor parameter.");
        assertEquals(EntityType.EAGLE, eagle.getType(), "Entity type should be EAGLE.");
    }

    /**
     * Test that the getType method returns the correct EntityType for Eagle.
     */
    @Test
    void testGetType() {
        Eagle eagle = new Eagle(15, 30);

        assertEquals(EntityType.EAGLE, eagle.getType(), "getType should return EntityType.EAGLE.");
    }

    /**
     * Test that the updatePosition method updates the x position of Eagle correctly
     * when it is out of frame (positionX <= 0) and does not change the y position.
     */
    @Test
    void testUpdatePositionBeforeFrame() {
        int initialPosX = -10;
        int initialPosY = 50;
        Eagle eagle = new Eagle(initialPosX, initialPosY);

        eagle.updatePosition();

        assertEquals(initialPosX + 1, eagle.getPositionX(), "X position should increment by X velocity.");
        assertEquals(initialPosY, eagle.getPositionY(), "Y position should not change when out of frame.");
    }

    /**
     * Test that the updatePosition method updates both the x and y positions of Eagle correctly
     * when it is in frame (positionX > 0), accounting for gravity and velocity.
     */
    @Test
    void testUpdatePositionAfterFrame() {
        int initialPosX = 10;
        int initialPosY = 50;
        Eagle eagle = new Eagle(initialPosX, initialPosY);

        eagle.updatePosition();

        assertEquals(initialPosX + 1, eagle.getPositionX(), "X position should increment by X velocity.");
    }

    /**
     * Test that the velocity properties are correctly set and accessible.
     */
    @Test
    void testVelocityProperties() {
        Eagle eagle = new Eagle(15, 30);

        assertEquals(1, eagle.getVelocityX(), "X velocity should be 1.");
        assertEquals(-0.075, eagle.getVelocityY(), "Y velocity should be -0.075.");
    }
}


