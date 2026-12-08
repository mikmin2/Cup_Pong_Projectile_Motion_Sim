package org.example.projectilemotion;

import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.media.AudioClip;

import java.util.Objects;

public class ResultsView extends VBox {
    private final SceneManager sceneManager;

    /**
     * Creates the results screen for the completed level.
     *
     * @param sceneManager the object responsible for screen navigation
     * @param level the Level object containing the game results
     * @param levelNumber the completed level number
     */
    String buttonClickSoundPath = Objects.requireNonNull(
            getClass().getResource("/mixkit-on-or-off-light-switch-tap-2585_8k_mono.wav")
    ).toExternalForm();
    private final AudioClip buttonClickSound = new AudioClip(buttonClickSoundPath);
    String victorySoundPath = Objects.requireNonNull(
            getClass().getResource("/mixkit-correct-positive-answer-949_8k_mono.wav")
    ).toExternalForm();
    private final AudioClip victorySound = new AudioClip(victorySoundPath);
    String lossSoundPath = Objects.requireNonNull(
            getClass().getResource("/mixkit-player-losing-or-failing-2042_8k_mono.wav")
    ).toExternalForm();
    private final AudioClip lossSound = new AudioClip(lossSoundPath);
    public ResultsView(SceneManager sceneManager,
                       Level level,
                       int levelNumber) {

        this.sceneManager = sceneManager;

        setPrefSize(1000, 800);

        setAlignment(Pos.CENTER);

        setSpacing(20);

        setPadding(new Insets(40));

        int totalCups = level.getCups().length;

        int score = totalCups - level.getRemainingUnscoredCups();

        int maxAttempts = level.getMaxAttempts();

        int attemptsUsed = maxAttempts - level.getAttemptsRemaining();

        boolean won = level.getRemainingUnscoredCups() == 0;


        if (won) {

            setStyle("-fx-background-color: #202c25;");

        } else {

            setStyle("-fx-background-color: #302323;");
        }

        Label heading = new Label(
                "CUP PONG | LEVEL " + levelNumber
        );

        heading.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-text-fill: tan;" +
                        "-fx-font-weight: bold;"
        );

        Label resultTitle = new Label();

        if (won) {
            victorySound.play();
            resultTitle.setText("YOU WIN!");

            resultTitle.setStyle(
                    "-fx-font-size: 80px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: lightgreen;"
            );

        } else {
            lossSound.play();
            resultTitle.setText("YOU LOSE!");

            resultTitle.setStyle(
                    "-fx-font-size: 80px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: crimson;"
            );
        }

        Label levelName = new Label(
                level.getLevelName(levelNumber)
        );

        levelName.setStyle(
                "-fx-font-size: 25px;" +
                        "-fx-text-fill: white;"
        );

        Label message = new Label();

        if (won) {

            message.setText("Level successfully completed!");

        } else {

            message.setText("No attempts remaining.");
        }

        message.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-text-fill: lightgrey;"
        );

        Label scoreLabel = new Label(
                "Final Score: " + score + " / " + totalCups
        );

        scoreLabel.setStyle(
                "-fx-font-size: 24px;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        // Displays the number of attempts used.
        Label attemptsLabel = new Label(
                "Attempts Used: " +
                        attemptsUsed + " / " + maxAttempts
        );

        attemptsLabel.setStyle(
                "-fx-font-size: 24px;" +
                        "-fx-text-fill: white;"
        );

        getChildren().addAll(
                heading,
                resultTitle,
                levelName,
                message,
                scoreLabel,
                attemptsLabel
        );

        if (won && levelNumber < 10) {

            Button nextLevelButton = new Button("NEXT LEVEL");

            nextLevelButton.setPrefSize(250, 50);

            nextLevelButton.setStyle(
                    "-fx-background-color: darkgreen;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;"
            );

            nextLevelButton.setOnAction(e ->
                    sceneManager.showGameplay(levelNumber + 1));

            getChildren().add(nextLevelButton);
        }

        if (!won) {

            Button retryButton = new Button("TRY AGAIN");

            retryButton.setPrefSize(250, 50);

            retryButton.setStyle(
                    "-fx-background-color: crimson;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;"
            );

            retryButton.setOnAction(e -> {
                buttonClickSound.play();
                    sceneManager.showGameplay(levelNumber);});

            getChildren().add(retryButton);
        }

        if (won && levelNumber == 10) {

            Label completionMessage = new Label(
                    "FINAL CHALLENGE COMPLETED!"
            );

            completionMessage.setStyle(
                    "-fx-font-size: 24px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: gold;"
            );

            getChildren().add(completionMessage);
        }

        Button levelSelectionButton =
                new Button("LEVEL SELECTION");

        levelSelectionButton.setPrefSize(250, 50);

        levelSelectionButton.setOnAction(e -> {
                    buttonClickSound.play();
                    sceneManager.showLevelSelection();
                });

        Button mainMenuButton = new Button("MAIN MENU");

        mainMenuButton.setPrefSize(250, 50);

        mainMenuButton.setOnAction(e -> {
                buttonClickSound.play();
                sceneManager.showStartMenu();});

        getChildren().addAll(
                levelSelectionButton,
                mainMenuButton
        );
    }
}
