package com.mycompany.mavenproject3;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        Label timerLabel = new Label("05:00");
        timerLabel.setStyle("-fx-font-size: 36px;");

        Button startBtn = new Button("Iniciar");
        Button pauseBtn = new Button("Pausar");
        Button resetBtn = new Button("Reiniciar");

        final int[] seconds = {300};

        final Timeline[] timeline = new Timeline[1];

        timeline[0] = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> {
                seconds[0]--;
                int min = seconds[0] / 60;
                int sec = seconds[0] % 60;
                timerLabel.setText(String.format("%02d:%02d", min, sec));

                if (seconds[0] <= 0) {
                    timerLabel.setText("¡Tiempo terminado!");
                    timeline[0].stop();
                }
            })
        );
        timeline[0].setCycleCount(Timeline.INDEFINITE);

        startBtn.setOnAction(e -> timeline[0].play());
        pauseBtn.setOnAction(e -> timeline[0].pause());
        resetBtn.setOnAction(e -> {
            timeline[0].stop();
            seconds[0] = 300;
            timerLabel.setText("05:00");
        });

        VBox root = new VBox(15, timerLabel, startBtn, pauseBtn, resetBtn);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 300, 250);
        stage.setTitle("Temporizador de Cocina");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
