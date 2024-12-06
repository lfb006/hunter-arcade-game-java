package org.skeet;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.skeet.Menu.MenuController;

import java.io.IOException;

/**
 * The main class where the skeet shooter game is run.
 */
public class Main extends Application implements Runnable {

    /** The game manager that stores all the data for this game. */
    private GameManager theModel;

    /** The view that we display to the user. */
    private GameView theView;

    /** The controller that handles all the inputs and keeps the model and view up to date with each other. */
    private Controller theController;

    private int numEntities;

    private final int numThreads = 5;

    private int currentNumThreads = 0;

    public void init() throws Exception {
        super.init();
        this.theModel = new GameManager();
        this.theView = new GameView(this.theModel);
        this.theController = new Controller(theModel, theView);
        numEntities = theModel.getEntities().size();
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        /*Scene scene = null;
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Views/menu.fxml"));
            Parent root = loader.load();
            scene = new Scene(root);

            primaryStage.setTitle("SKEET");
            primaryStage.setResizable(false);
            primaryStage.setScene(scene);
            primaryStage.setHeight(1024);
            primaryStage.setWidth(1792);
            primaryStage.show();

            MenuController controller = loader.getController();

        } catch (IOException e) {
            e.printStackTrace();
        } */

        Scene scene = new Scene(theView.getRoot());
        primaryStage.setTitle("SKEET");
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.setHeight(1024);
        primaryStage.setWidth(1792);
        primaryStage.show();

        // Add css styling to the scene graph
        this.theView.getRoot().getStyleClass().add("root");
        this.theView.getBullseyePane().getStyleClass().add("bullseye");
        scene.getStylesheets().add(getClass().getResource("/GameView.css").toExternalForm());

        primaryStage.show();

        for(int i = 0; i < numThreads; i++) {
            this.run();
            currentNumThreads++;
        }


       /* AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                for(Entity entity: theModel.getEntities()) {
                    entity.updatePosition();
                }
            }
        };
        timer.start();

        */
    }

    public void run() {
        int blockSize = numEntities / numThreads;
        int start = currentNumThreads * (numEntities / numThreads);
        System.out.printf("Starting thread with start: %d\n", start);
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                int end = start + blockSize - 1;
                int currentNumEntities = theModel.getEntities().size();
                if(start + blockSize - 1 > currentNumEntities) {
                    end = currentNumEntities;
                }
                System.out.println("End: " + end);
                System.out.println("Num Entities: " + currentNumEntities);
                for(int i = start; i < end; i++) {
                    Entity entity = theModel.getEntities().get(i);
                    entity.updatePosition();
                }
            }
        };
        timer.start();
    }
}