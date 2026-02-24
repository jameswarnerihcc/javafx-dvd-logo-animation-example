package org.example;


import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application {

    private static DVDLogo dvdLogo;

    static void main() {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        dvdLogo = new DVDLogo();

        Pane pane = new Pane(dvdLogo.getDvdImageView());

        // animation
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(10), event -> dvdLogo.moveLogo()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        Scene scene = new Scene(pane, 800, 800);

        stage.setScene(scene);
        stage.setTitle("DVD Screensaver");
        stage.show();
    }


}
