package org.skeet;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private GameManager theModel;
    private GameView theView;

    public void init() throws Exception {
        super.init();
        this.theModel = new GameManager();
        this.theView = new GameView(this.theModel);
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("SKEET");
        primaryStage.setResizable(false);
        Scene scene = new Scene(this.theView.getRoot());

        primaryStage.setScene(scene);
        scene.getStylesheets().add(this.getClass().getResource("GameView.css").toExternalForm());
        primaryStage.show();
    }
}
