/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jameson McParland
 * Section: 9 --> 9:50
 * Date: 12/9/2024
 * Time: 7:03 PM
 *
 * Project: csci205_final_project
 * Package: org.skeet
 * Class: PlayerTest
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skeet.models.Gun;
import org.skeet.models.Player;

import static org.junit.jupiter.api.Assertions.*;

// Test class for Player
public class PlayerTest {
    private Player player;
    private Gun gun;

    @BeforeEach
    public void setUp() {
        player = new Player("John", gun, 5); // Initial ammo is 5
    }

    @Test
    public void testPlayerConstructor() {
        assertEquals("John", player.getName());
        assertEquals(5, player.getAmmoLeft());
    }

    @Test
    public void testShootDecreasesAmmo() {
        player.shoot();
        assertEquals(4, player.getAmmoLeft());
    }

    @Test
    public void testReloadGun() {
        player.reloadGun();
        assertEquals(gun.getMagazineCap(), player.getAmmoLeft());
    }

    @Test
    public void testSetName() {
        player.setName("Doe");
        assertEquals("Doe", player.getName());
    }

    @Test
    public void testSetAmmoLeft() {
        player.setAmmoLeft(8);
        assertEquals(8, player.getAmmoLeft());
    }
}
