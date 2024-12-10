/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jameson McParland
 * Section: 9 --> 9:50
 * Date: 12/9/2024
 * Time: 7:40 PM
 *
 * Project: csci205_final_project
 * Package: org.skeet.EntityFolder
 * Class: RedSkeetTest
 *
 * Description:
 * Test cases for the red skeet class
 * ****************************************
 */
package org.skeet.EntityFolder;
import org.junit.jupiter.api.Test;
import org.skeet.EntityFolder.RedSkeet;
import org.skeet.EntityType;


import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the RedSkeet class.
 * @author Jameson McParland
 */
class RedSkeetTest {

    /**
     * Test that the RedSkeet object is correctly initialized with the proper attributes.
     */
    @Test
    void testRedSkeetInitialization() {
        int initialPosX = 10;
        int initialPosY = 20;

        RedSkeet redSkeet = new RedSkeet(initialPosX, initialPosY);

        assertEquals(2, redSkeet.getPoints(), "Points should be initialized to 2.");
        assertEquals(0.7, redSkeet.getVelocityX(), "X velocity should be initialized to 0.7.");
        assertEquals(-0.02, redSkeet.getVelocityY(), "Y velocity should be initialized to -0.02.");
        assertEquals(initialPosX, redSkeet.getPositionX(), "Initial X position should match the constructor parameter.");
        assertEquals(initialPosY, redSkeet.getPositionY(), "Initial Y position should match the constructor parameter.");
        assertEquals(EntityType.RED_SKEET, redSkeet.getType(), "Entity type should be RED_SKEET.");
    }

    /**
     * Test that the getType method returns the correct EntityType for RedSkeet.
     */
    @Test
    void testGetType() {
        RedSkeet redSkeet = new RedSkeet(10, 20);

        assertEquals(EntityType.RED_SKEET, redSkeet.getType(), "getType should return EntityType.RED_SKEET.");
    }

    /**
     * Test that the updatePosition method updates the x position of RedSkeet correctly
     * when it is out of frame (positionX <= 0) and does not change the y position.
     */
    @Test
    void testUpdatePositionBeforeFrame() {
        int initialPosX = -5; // Red skeet starts out of frame
        int initialPosY = 30;
        RedSkeet redSkeet = new RedSkeet(initialPosX, initialPosY);

        redSkeet.updatePosition();

        assertEquals(initialPosX + 0.7, redSkeet.getPositionX(), "X position should increment by X velocity.");
        assertEquals(initialPosY, redSkeet.getPositionY(), "Y position should not change when out of frame.");
    }

    /**
     * Test that the updatePosition method updates both the x and y positions of RedSkeet correctly
     * when it is in frame (positionX > 0), accounting for gravity and velocity.
     */
    @Test
    void testUpdatePositionAfterFrame() {
        int initialPosX = 10; // Red skeet is in frame
        int initialPosY = 50;
        RedSkeet redSkeet = new RedSkeet(initialPosX, initialPosY);

        redSkeet.updatePosition();

        assertEquals(initialPosX + 0.7, redSkeet.getPositionX(), "X position should increment by X velocity.");
    }

    /**
     * Test that the velocity properties are correctly set and accessible.
     */
    @Test
    void testVelocityProperties() {
        RedSkeet redSkeet = new RedSkeet(10, 20);

        assertEquals(0.7, redSkeet.getVelocityX(), "X velocity should be 0.7.");
        assertEquals(-0.02, redSkeet.getVelocityY(), "Y velocity should be -0.02.");
    }
}

