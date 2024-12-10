package org.skeet.EntityFolder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * A test class to make sure the BlueSkeet is working properly.
 *
 * @author Alex Searle.
 */
class BlueSkeetTest {

    /** Starting x position to use for testing. */
    private static final int POS_X = 0;

    /** Starting y position to use for testing. */
    private static final int POS_Y = 100;

    /** The blue skeet that will be used for test. */
    private BlueSkeet skeet;

    /** The force of gravity for all objects. */
    private static final double GRAVITY = 0.0001;

    /** A margin of error for comparing double values. */
    private final double EPSILON = 10E-3;

    @BeforeEach
    void setUp() {
        skeet = new BlueSkeet(POS_X, POS_Y);
    }

    /**
     * A test to make sure that the update position class works as expected.
     */
    @Test
    void updatePosition() {
        // Store original y velocity
        double originalYVelocity = skeet.getVelocityY();

        // Make sure that the skeet starts in the right place
        assertEquals(POS_X, skeet.getPositionX());
        assertEquals(POS_Y, skeet.getPositionY());

        // Make sure that the skeet moves to the correct position when it is updated and that the velocityY is
        // updated to the correct value
        skeet.updatePosition();
        assertEquals(skeet.getPositionX(), POS_X + skeet.getVelocityX(), EPSILON);
        assertEquals(skeet.getPositionY(), POS_Y + (skeet.getVelocityY() + GRAVITY), EPSILON);
        assertEquals(skeet.getVelocityY(), originalYVelocity + GRAVITY, EPSILON);
    }
}