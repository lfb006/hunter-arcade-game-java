/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jameson McParland
 * Section: 9 --> 9:50
 * Date: 12/9/2024
 * Time: 7:42 PM
 *
 * Project: csci205_final_project
 * Package: org.skeet.EntityFolder
 * Class: YellowSkeetTest
 *
 * Description:
 * Test cases for the Yellow Skeet
 * ****************************************
 */
package org.skeet.EntityFolder;
import org.junit.jupiter.api.Test;
import org.skeet.EntityType;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the YellowSkeet class.
 * @author Jameson McParland
 */
class YellowSkeetTest {

    /**
     * Test that the YellowSkeet object is correctly initialized with the proper attributes.
     */
    @Test
    void testYellowSkeetInitialization() {
        int initialPosX = 15;
        int initialPosY = 25;

        YellowSkeet yellowSkeet = new YellowSkeet(initialPosX, initialPosY);

        assertEquals(3, yellowSkeet.getPoints(), "Points should be initialized to 3.");
        assertEquals(0.6, yellowSkeet.getVelocityX(), "X velocity should be initialized to 0.6.");
        assertEquals(-0.03, yellowSkeet.getVelocityY(), "Y velocity should be initialized to -0.03.");
        assertEquals(initialPosX, yellowSkeet.getPositionX(), "Initial X position should match the constructor parameter.");
        assertEquals(initialPosY, yellowSkeet.getPositionY(), "Initial Y position should match the constructor parameter.");
        assertEquals(EntityType.YELLOW_SKEET, yellowSkeet.getType(), "Entity type should be YELLOW_SKEET.");
    }

    /**
     * Test that the getType method returns the correct EntityType for YellowSkeet.
     */
    @Test
    void testGetType() {
        YellowSkeet yellowSkeet = new YellowSkeet(10, 20);

        assertEquals(EntityType.YELLOW_SKEET, yellowSkeet.getType(), "getType should return EntityType.YELLOW_SKEET.");
    }

    /**
     * Test that the updatePosition method updates the x position of YellowSkeet correctly
     * when it is out of frame (positionX <= 0) and does not change the y position.
     */
    @Test
    void testUpdatePositionBeforeFrame() {
        int initialPosX = -10; // Yellow skeet starts out of frame
        int initialPosY = 30;
        YellowSkeet yellowSkeet = new YellowSkeet(initialPosX, initialPosY);

        yellowSkeet.updatePosition();

        assertEquals(initialPosX + 0.6, yellowSkeet.getPositionX(), "X position should increment by X velocity.");
        assertEquals(initialPosY, yellowSkeet.getPositionY(), "Y position should not change when out of frame.");
    }

    /**
     * Test that the updatePosition method updates both the x and y positions of YellowSkeet correctly
     * when it is in frame (positionX > 0), accounting for gravity and velocity.
     */
    @Test
    void testUpdatePositionAfterFrame() {
        int initialPosX = 10; // Yellow skeet is in frame
        int initialPosY = 50;
        YellowSkeet yellowSkeet = new YellowSkeet(initialPosX, initialPosY);

        yellowSkeet.updatePosition();

        assertEquals(initialPosX + 0.6, yellowSkeet.getPositionX(), "X position should increment by X velocity.");
    }

    /**
     * Test that the velocity properties are correctly set and accessible.
     */
    @Test
    void testVelocityProperties() {
        YellowSkeet yellowSkeet = new YellowSkeet(15, 30);

        assertEquals(0.6, yellowSkeet.getVelocityX(), "X velocity should be 0.6.");
        assertEquals(-0.03, yellowSkeet.getVelocityY(), "Y velocity should be -0.03.");
    }
}

