package org.example.projectilemotion;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Objects;


public class SceneManager {
    private final Stage stage;

    String buttonClickSoundPath = Objects.requireNonNull(
            getClass().getResource("/mixkit-on-or-off-light-switch-tap-2585_8k_mono.wav")
    ).toExternalForm();
    private final AudioClip buttonClickSound = new AudioClip(buttonClickSoundPath);

    /**
     * Constructor that initializes the SceneManager
     * with the game's primary stage.
     *
     * @param stage the primary window used to display
     *              the different game screens
     */
    public SceneManager(Stage stage) {
        this.stage = stage;
    }

    /**
     * Changes the current scene displayed on the stage.
     * Stops and clears any previous ball animation before
     * displaying the new scene.
     *
     * @param root the root container of the new scene
     */
    public void changeScene(Parent root) {

        Scene scene = new Scene(root, 1000, 800);

        stage.setScene(scene);
    }

    /**
     * Creates and displays the main menu of the game.
     * Passes the current SceneManager to the StartMenu
     * so that its buttons can navigate between screens.
     */
    public void showStartMenu() {

        StartMenu menu = new StartMenu(this);

        changeScene(menu);
    }

    /**
     * Creates and displays the level selection screen.
     * Generates ten buttons representing the available levels
     * and arranges them in a grid.
     *
     * Each level button opens its corresponding gameplay
     * screen, while the Main Menu button returns the player
     * to the start menu.
     *
     * This is a rough design and will be changed
     */
    public void showLevelSelection() {

        VBox layout = new VBox(30);

        layout.setAlignment(Pos.CENTER);

        layout.setStyle(
                "-fx-background-color: linear-gradient(to bottom left, #131817, #4c4c3c);"
        );

        Label title = new Label("SELECT LEVEL");

        title.setStyle(
                "-fx-font-size: 42px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: lightGrey;"
        );

        GridPane levels = new GridPane();

        levels.setAlignment(Pos.CENTER);
        levels.setHgap(15);
        levels.setVgap(15);

        for (int i = 1; i <= 10; i++) {

            int selectedLevel = i;

            Button button = new Button("Level " + i);
            button.setStyle(
                    "-fx-background-color: crimson;" +
                    "-fx-background-radius: 6;" +
                    "-fx-text-fill: #131817;" +
                    "-fx-font-size: 20;" +
                    "-fx-font-weight: bold");

            button.setPrefSize(130, 90);

            button.setOnAction(e -> {
                    buttonClickSound.play();
                        showGameplay(selectedLevel);
                    });

            levels.add(
                    button,
                    (i - 1) % 5,
                    (i - 1) / 5
            );
        }
        Button backButton = new Button("MAIN MENU");

        backButton.setOnAction(e -> {
            buttonClickSound.play();
            showStartMenu();
        });

        layout.getChildren().addAll(
                title,
                levels,
                backButton
        );
        changeScene(layout);
    }

    /**
     * Creates and displays the gameplay screen for
     * the selected level.
     *
     * Uses a scene with dimensions of 700 by 700 to
     * match the gameplay area's dimensions.
     *
     * @param levelNumber the level selected by the player
     */
    public void showGameplay(int levelNumber) {

        GameView gameView = new GameView(this, levelNumber);

        Scene scene = new Scene(gameView, 1000, 700);

        stage.setScene(scene);
    }

    /**
     * Creates and displays the results screen after
     * the player completes or fails a level.
     *
     * @param level the completed Level object
     * @param levelNumber the completed level number
     */
    public void showResults(Level level, int levelNumber) {

        ResultsView results = new ResultsView(
                this,
                level,
                levelNumber
        );

        changeScene(results);
    }

}
