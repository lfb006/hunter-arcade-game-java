package org.skeet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skeet.models.GameManager;

import static org.junit.jupiter.api.Assertions.*;

/**
 * A test class to make sure that GameManger is working properly.
 *
 * @author Alex Searle
 */
class GameManagerTest {

    /** The game manager that will control the logic of our game. */
    private GameManager gameManager;

    @BeforeEach
    void setUp() {
        gameManager = new GameManager();
    }

    /**
     * A test to make sure that the score updates properly.
     */
    @Test
    void updateScore() {
        // Make sure that the score is initialized to zero
        assertEquals(0, gameManager.getScore());

        // Check that updating the score increases the score by the proper amount
        gameManager.updateScore(10);
        assertEquals(10, gameManager.getScore());

        // Make sure that negative values do not affect the score because the score should not be able to decrease
        gameManager.updateScore(-5);
        assertEquals(10, gameManager.getScore());
    }

    /**
     * A test to make sure that the entities are created properly.
     */
    @Test
    void initEntities() {
        // Make sure that the entity list gets initialized with 50 entities
        assertEquals(50, gameManager.getEntities().size());
    }
}