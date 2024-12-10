/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jameson McParland
 * Section: 9 --> 9:50
 * Date: 12/9/2024
 * Time: 7:35 PM
 *
 * Project: csci205_final_project
 * Package: org.skeet.EntityFolder
 * Class: DeerTest
 *
 * Description:
 * Test cases for the deer class
 * ****************************************
 */
package org.skeet.EntityFolder;

import org.junit.jupiter.api.Test;
import org.skeet.EntityFolder.Deer;
import org.skeet.EntityType;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Deer class.
 * @author Jameson McParland
 */
class DeerTest {

    /**
     * Test that the Deer object is correctly initialized with the proper attributes.
     */
    @Test
    void testDeerInitialization() {
        int initialPosX = 10;
        int initialPosY = 20;

        Deer deer = new Deer(initialPosX, initialPosY);

        assertEquals(5, deer.getPoints(), "Points should be initialized to 5.");
        assertEquals(0.7, deer.getVelocityX(), "X velocity should be initialized to 0.7.");
        assertEquals(0, deer.getVelocityY(), "Y velocity should be initialized to 0.");
        assertEquals(initialPosX, deer.getPositionX(), "Initial X position should match the constructor parameter.");
        assertEquals(initialPosY, deer.getPositionY(), "Initial Y position should match the constructor parameter.");
        assertEquals(EntityType.DEER, deer.getType(), "Entity type should be DEER.");
    }

    /**
     * Test that the updatePosition method updates only the x position of the Deer,
     * while leaving the y position unchanged.
     */
    @Test
    void testUpdatePosition() {
        int initialPosX = 10;
        int initialPosY = 20;
        Deer deer = new Deer(initialPosX, initialPosY);

        deer.updatePosition();

        assertEquals(initialPosX + 0.7, deer.getPositionX(), "X position should increment by X velocity (0.7).");
        assertEquals(initialPosY, deer.getPositionY(), "Y position should remain unchanged.");
    }

    /**
     * Test that the getType method returns the correct EntityType for Deer.
     */
    @Test
    void testGetType() {
        Deer deer = new Deer(10, 20);

        assertEquals(EntityType.DEER, deer.getType(), "getType should return EntityType.DEER.");
    }

    /**
     * Test that the velocity properties (X and Y) are correctly initialized.
     */
    @Test
    void testVelocityProperties() {
        Deer deer = new Deer(10, 20);

        assertEquals(0.7, deer.getVelocityX(), "X velocity should be 0.7.");
        assertEquals(0, deer.getVelocityY(), "Y velocity should be 0.");
    }

    /**
     * Test that the Y position of the Deer remains unchanged when updatePosition is called.
     */
    @Test
    void testYPositionUnchanged() {
        int initialPosX = 10;
        int initialPosY = 20;
        Deer deer = new Deer(initialPosX, initialPosY);

        deer.updatePosition();

        assertEquals(initialPosY, deer.getPositionY(), "Y position should remain unchanged after updatePosition.");
    }
}


