package org.example.projectilemotion;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.*;
import javafx.scene.shape.*;

import java.util.Objects;

public class StartMenu extends StackPane {

    private final SceneManager sceneManager;

    String buttonClickSoundPath = Objects.requireNonNull(
            getClass().getResource("/mixkit-on-or-off-light-switch-tap-2585_8k_mono.wav")
    ).toExternalForm();
    private final AudioClip buttonClickSound = new AudioClip(buttonClickSoundPath);

    /**
     * Constructor that creates the main menu of the Cup Pong game.
     * Initializes the background, titles, navigation buttons,
     * and organizes the graphical components.
     *
     * @param sceneManager the class object that handles the different scenes
     */
    public StartMenu(SceneManager sceneManager) {

        this.sceneManager = sceneManager;

        setPrefSize(1000, 800);

        Pane background = createBackground();

        Label heading = new Label("A PROJECTILE MOTION EXPERIENCE");

        heading.setStyle(
                "-fx-font-size: 13px;" + "-fx-text-fill: tan;" + "-fx-font-weight: bold;"
        );

        Label cupTitle = new Label("CUP");

        cupTitle.setStyle(
                "-fx-font-size: 120px;" + "-fx-font-weight: bold;" + "-fx-text-fill: lightGrey;"
        );

        Label pongTitle = new Label("PONG");

        pongTitle.setStyle(
                "-fx-font-size: 120px;" + "-fx-font-weight: bold;" + "-fx-text-fill: crimson;"
        );

        VBox titles = new VBox(-30);

        titles.getChildren().addAll(
                cupTitle,
                pongTitle
        );

        Label subtitle = new Label(
                "Precision. Physics. Performance."
        );

        subtitle.setStyle(
                "-fx-font-size: 20px;" + "-fx-text-fill: BLANCHEDALMOND;"
        );

        Button playButton = new Button("PLAY");

        playButton.setStyle(
                "-fx-background-color: CRIMSON;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;"
        );

        Button instructionsButton = new Button("HOW TO PLAY");

        Button exitButton = new Button("EXIT");

        playButton.setOnAction(e -> {
            buttonClickSound.play();
                sceneManager.showLevelSelection();});

        instructionsButton.setOnAction(e -> {
            buttonClickSound.play();
                showInstructions();});

        exitButton.setOnAction(e -> {
            buttonClickSound.play();
                Platform.exit();});

        VBox buttons = new VBox(15);

        buttons.getChildren().addAll(
                playButton,
                instructionsButton,
                exitButton
        );

        Label footer = new Label(
                "10 LEVELS  |  ONE CHALLENGE"
        );

        footer.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: TAN;" +
                        "-fx-font-weight: bold;"
        );

        VBox menu = new VBox(25);

        menu.setAlignment(Pos.CENTER_LEFT);
        menu.setPadding(new Insets(60));

        menu.getChildren().addAll(
                heading,
                titles,
                subtitle,
                buttons,
                footer
        );

        getChildren().addAll(background, menu);
    }
    /**
     * Creates the decorative background of the main menu using
     * JavaFX shapes, gradients, cups, and a ball.
     *
     * @return the Pane containing all background objects
     */
    private Pane createBackground() {

        Pane background = new Pane();
        background.setPrefSize(1000, 800);
        Rectangle wall = new Rectangle(1000, 800);

        wall.setFill(new LinearGradient(
                0, 0, 1, 1,
                true,
                CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#131817")),
                new Stop(1, Color.web("#4c4c3c"))
        ));

        Polygon table = new Polygon(
                0, 600,
                1000, 425,
                1000, 800,
                0, 800
        );

        table.setFill(new LinearGradient(
                0, 0, 0, 1,
                true,
                CycleMethod.NO_CYCLE,
                new Stop(0, Color.TAN),
                new Stop(1, Color.BROWN)
        ));

        background.getChildren().addAll(
                wall,
                table
        );

        Group woodGrain = new Group();

        for (int i = 0; i < 16; i++) {
            Line grain = new Line(
                    0, 600 + i * 15,
                    1000, 425 + i * 26
            );

            grain.setStroke(Color.BEIGE);
            grain.setOpacity(0.15);
            woodGrain.getChildren().add(grain);
        }

        woodGrain.setClip(new Polygon(
                0, 600,
                1000, 425,
                1000, 800,
                0, 800
        ));

        background.getChildren().add(woodGrain);

        addCup(background, 700, 320, 1.1);
        addCup(background, 830, 300, 1.1);
        addCup(background, 890, 380, 1.0);
        addCup(background, 740, 440, 1.3);
        addCup(background, 865, 490, 1.3);

        Ellipse ballShadow = new Ellipse(680, 690, 35, 10);

        ballShadow.setFill(Color.rgb(0, 0, 0, 0.4));

        Circle ball = new Circle(675, 660, 30);

        ball.setFill(new RadialGradient(
                0, 0,
                0.3, 0.3,
                0.8,
                true,
                CycleMethod.NO_CYCLE,
                new Stop(0, Color.WHITE),
                new Stop(1, Color.BEIGE)
        ));
        background.getChildren().addAll(
                ballShadow,
                ball
        );

        background.setMouseTransparent(true);

        return background;
    }
    /**
     * Creates a cup and adds it to the background.
     * Uses the existing Cup class and adjusts its position and size.
     *
     * @param background the Pane where the cup will be displayed
     * @param x the horizontal position of the cup
     * @param y the vertical position of the cup
     * @param scale the size multiplier applied to the cup
     */
    private void addCup(Pane background,
                                  double x,
                                  double y,
                                  double scale) {

        Cup cup = new Cup(x, y,null);

        cup.setScaleX(scale);
        cup.setScaleY(scale);

        background.getChildren().add(cup);
    }

    private void showInstructions() {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("How to Play");

        alert.setHeaderText("Cup Pong Instructions");

        alert.setContentText(
                "1. Select one of the ten levels.\n\n" +
                        "2. Adjust the launch angle.\n\n" +
                        "3. Adjust the initial velocity.\n\n" +
                        "4. Press SHOOT to launch the ball.\n\n" +
                        "5. Land the ball inside every cup " +
                        "before running out of attempts.\n\n" +
                        "6. Complete all ten levels."
        );

        alert.showAndWait();
    }


}
