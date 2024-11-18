/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Alex Searle
 * Section: 9 --> 9:50
 * Date: 11/13/2024
 * Time: 9:19 AM
 *
 * Project: csci205_final_project
 * Package: org.skeet
 * Class: skeetType
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet;


import javafx.scene.image.Image;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.Pane;

import java.util.stream.Stream;

public class GameView {

    private Pane root;

    private GameManager theModel;


    public Pane getRoot() {
        return root;
    }

    public GameView(GameManager theModel) {
        this.theModel = theModel;

        initSceneGraph();
        initStyle();
    }
    public void initSceneGraph() {
        root = new Pane();
    }
    public void initStyle() {

    }
}
