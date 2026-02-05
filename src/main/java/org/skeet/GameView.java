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

import java.util.ArrayList;
import javafx.scene.ImageCursor;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.skeet.models.Entity;
import org.skeet.models.EntityType;
import org.skeet.models.GameManager;



/**
 * A class the creates the javafx scene graph for skeet shooter game.
 *
 * @author Alex Searle, Luis Barrios
 */
public class GameView {

    /** The root node of our scene graph. */
    private Pane root;

    /** The Vbox that displays the score. */
    private VBox scorePane;

    /** The score value to be displayed. */
    private Label lblScoreValue;

    /** The label of the score. */
    private Label lblScore;

    /** The pane that will act as our cursor */
    private Pane bullseyePane;

    /** Array list of labels that will represent the entities in the scene. */
    private ArrayList<Label> entities;

    /** The model that contains all the game information. */
    private GameManager theModel;


    /**
     * Creates a new game view object that will contain all the data to display our scene.
     *
     * @param theModel - a GameManger object that contains all the data about the game.
     */
    public GameView(GameManager theModel) {
        this.theModel = theModel;

        initSceneGraph();
        initStyle();
    }

    /**
     * Set up the scene graph for our game.
     */
    public void initSceneGraph() {
        // Set up all the objects in the scene graph
        root = new Pane();
        scorePane = new VBox();
        lblScoreValue = new Label("0");
        lblScore = new Label("Score:");

        // Position the score board and add the labels to it
        scorePane.relocate(50, 30);
        scorePane.getChildren().add(lblScore);
        scorePane.getChildren().add(lblScoreValue);

        // Set up the pane that will have the background image of our scope
        bullseyePane = new Pane();
        bullseyePane.setPrefSize(100, 100);


        // Add all the elements to the scene graph
        root.getChildren().addAll(scorePane, bullseyePane);

        // Add all the skeets and animals to the scene graph
        entities = new ArrayList<>();
        for (Entity entity : theModel.getEntities()) {
            Label newEntity = new Label();
            entities.add(newEntity);
            root.getChildren().add(newEntity);
        }
    }

    /**
     * Set up the styling for the components in our scene graph.
     */
    public void initStyle() {
        // Set the color of the score board to yellow
        lblScoreValue.setTextFill(Color.YELLOW);
        lblScore.setTextFill(Color.YELLOW);

        // Set the font of the score board to Liberation Mono
        lblScoreValue.setFont(Font.font("Liberation Mono", FontWeight.BOLD, 20));
        lblScore.setFont(Font.font("Liberation Mono", FontWeight.BOLD, 20));

        // Set up a blank cursor so we can make the bullseye bigger
        // Created with help from:
        // https://stackoverflow.com/questions/21894882/how-to-create-custom-cursor-in-javafx
        Image cursorImage = new Image(this.getClass()
                .getClassLoader()
                .getResourceAsStream("Empty.png"));

        root.setCursor(new ImageCursor(cursorImage));

        // Set the images for all the entities
        for (int i = 0; i < entities.size(); i++) {
            Entity entity = theModel.getEntities().get(i);
            EntityType type = entity.getType();
            Label entityLabel = entities.get(i);

            Image image = new Image(this.getClass()
                    .getClassLoader()
                    .getResourceAsStream(entity.getImageName()));

            ImageView imageView = new ImageView(image);
            switch (type) {
              case DEER:
                  imageView.setFitHeight(50);
                  imageView.setFitWidth(100);
                  break;
              case EAGLE:
                  imageView.setFitHeight(40);
                  imageView.setFitWidth(40);
                  break;
              default:
                  imageView.setFitHeight(20);
                  imageView.setFitWidth(20);
                  break;
            }

            entityLabel.setGraphic(imageView);
        }
    }

    /**
     * Returns the root node of the scene graph.
     *
     * @return The pane that is the root node of the scene graph.
     */
    public Pane getRoot() {
        return root;
    }

    /**
     * Returns lblScoreValue.
     *
     * @return the label showing the score.
     */
    public Label getLabelScore() {
        return lblScoreValue;
    }

    /**
     * Returns the pane that is acting as our cursor
     *
     * @return the bullseye pane
     */
    public Pane getBullseyePane() {
        return bullseyePane;
    }

    /**
     * Returns the array list of labels that are representing the entities
     *
     * @return Array list of labels
     */
    public ArrayList<Label> getEntities() {
        return entities;
    }
}
