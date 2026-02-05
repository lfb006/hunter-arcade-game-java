package org.skeet;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.skeet.controllers.GameController;
import org.skeet.models.Entity;
import org.skeet.models.GameManager;

/**
 * The main class where the skeet shooter game is run.
 *
 * @author Luis Barrios, Alex Searle
 */
public class Main extends Application implements Runnable {

    /** The game manager that stores all the data for this game. */
    private GameManager theModel;

    /** The view that we display to the user. */
    private GameView theView;

    /** The controller that handles all the inputs and keeps
     * the model and view up to date with each other. */
    private GameController theController;

    /** Total number of entities in the scene at the launch of the scene. */
    private int numEntities;

    /** The total number of threads for the application to use. */
    private final int NUM_THREADS = 5;

    /** The current number of running threads. */
    private int currentNumThreads = 0;

    /**
     * Initialize all the model, view and controller need to run the application.
     *
     * @throws Exception if the initialization fails.
     */
    public void init() throws Exception {
        super.init();
        this.theModel = new GameManager();
        this.theView = new GameView(this.theModel);
        this.theController = new GameController(theModel, theView);
        numEntities = theModel.getEntities().size();
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        //        Scene scene1 = null;
        //        try {
        //            FXMLLoader loader = new FXMLLoader(getClass()
        //            .getResource("/Views/menu.fxml"));
        //            Parent root = loader.load();
        //            scene1 = new Scene(root);
        //
        //            primaryStage.setTitle("Menu");
        //            primaryStage.setScene(scene1);
        //            primaryStage.setHeight(424);
        //            primaryStage.setWidth(600);
        //            primaryStage.show();
        //
        //            MenuController controller = loader.getController();
        //
        //        } catch (IOException e) {
        //            e.printStackTrace();
        //        }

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

        for (int i = 0; i < NUM_THREADS; i++) {
            this.run();
            currentNumThreads++;
        }
    }

    /**
     * From the runnable interface. This function is used to thread the updating of the entities
     * to help improve performance.
     */
    public void run() {
        // Get the block size and start based of the current number of threads already running
        int blockSize = numEntities / NUM_THREADS;
        int start = currentNumThreads * (numEntities / NUM_THREADS);

        // Animation Timer that runs the given code every frame
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                // Making sure that we don't index out of bounds
                int end = start + blockSize;
                int currentNumEntities = theModel.getEntities().size();
                if (start + blockSize > currentNumEntities) {
                    end = currentNumEntities;
                }

                for (int i = start; i < end; i++) {
                    Entity entity = theModel.getEntities().get(i);
                    entity.updatePosition();
                }
            }
        };
        timer.start();
    }
}