package org.example.projectilemotion;

import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import java.util.Objects;


public class GameView extends Pane {

    private final int WIDTH = 700;
    private final int HEIGHT = 700;
    private final int GROUND = 690;

    private final int START_X = 100;
    private final int START_Y = 500;

    private Ball[] balls;

    private Cup[] cups;
    private HitBox[] allHitBoxes;
    private Rectangle[] platforms;

    private Level level;

    private int levelNumber;

    private Slider angleSlider;
    private Slider velocitySlider;

    private Button shootButton;
    private Button mainMenuButton;

    private SceneManager sceneManager;

    Label attemptLabel = new Label();

    Label remainingCupsLabel = new Label();

    String buttonClickSoundPath = Objects.requireNonNull(
            getClass().getResource("/mixkit-on-or-off-light-switch-tap-2585_8k_mono.wav")
    ).toExternalForm();
    String ballCollisionSoundPath = Objects.requireNonNull(
            getClass().getResource("/mixkit-light-impact-on-the-ground-2070_8k_mono.wav")
    ).toExternalForm();
    String cupScoredSoundPath = Objects.requireNonNull(
            getClass().getResource("/mixkit-space-coin-win-notification-271_3__8k_mono.wav")
    ).toExternalForm();
    private final AudioClip buttonClickSound = new AudioClip(buttonClickSoundPath);
    private final AudioClip ballCollisionSound = new AudioClip(ballCollisionSoundPath);
    private final AudioClip cupScoredSound = new AudioClip(cupScoredSoundPath);

    /**
     * Constructor that initializes the gameplay screen,
     * creates the background, loads the selected level,
     * and initializes the gameplay controls.
     *
     * @param sceneManager the class object responsible
     *                     for switching between game screens
     * @param levelNumber the selected level number
     */
    public GameView(SceneManager sceneManager,
                    int levelNumber) {

        this.sceneManager = sceneManager;

        this.levelNumber = levelNumber;

        setPrefSize(1000, HEIGHT);

        setClip(new Rectangle(1000, HEIGHT));

        createBackground();

        loadLevel();

        createTopBar();

        createControls();
    }

    /**
     * Creates the background of the gameplay screen,
     * including the wall and floor using JavaFX shapes
     * and colors.
     */
    private void createBackground() {

        Rectangle wall = new Rectangle(WIDTH, HEIGHT);

        wall.setFill(new LinearGradient(
                0, 0, 0, 1,
                true,
                CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#242c28")),
                new Stop(1, Color.web("#55594b"))
        ));

        Rectangle floor = new Rectangle(
                0, GROUND,
                WIDTH, HEIGHT - GROUND
        );

        floor.setFill(Color.web("#b18458"));

        getChildren().addAll(wall, floor);
    }

    /**
     * Loads the selected level by creating its cups,
     * supporting platforms, collision hitboxes,
     * sliders and available balls.
     *
     * Collects the hitboxes from every cup into a single
     * array to simplify collision detection.
     */
    private void loadLevel() {

        level = new Level(levelNumber);

        angleSlider = new Slider(0, 90, 55);

        velocitySlider = new Slider(50, 300, 165);

        cups = level.getCups();

        platforms = new Rectangle[cups.length];

        balls = new Ball[level.getMaxAttempts()];

        attemptLabel.setText(
                String.format(
                        "%d attempts remaining",
                        level.getAttemptsRemaining()
                )
        );

        remainingCupsLabel.setText(
                String.format(
                        "%d cups remaining",
                        level.getRemainingUnscoredCups()
                )
        );

        allHitBoxes = new HitBox[cups.length * 3];

        attemptLabel.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-text-fill: white;"
        );

        remainingCupsLabel.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-text-fill: white;"
        );

        int index = 0;

        for (int i = 0; i < cups.length; i++) {

            platforms[i] = createPlatform(cups[i]);

            getChildren().add(platforms[i]);

            for (HitBox hitbox : cups[i].getHitBoxes()) {

                allHitBoxes[index] = hitbox;

                index++;
            }
        }

        velocitySlider.setShowTickLabels(true);

        velocitySlider.setShowTickMarks(true);

        velocitySlider.setMajorTickUnit(50);

        angleSlider.setShowTickLabels(true);

        angleSlider.setShowTickMarks(true);

        angleSlider.setMajorTickUnit(15);

        getChildren().addAll(cups);

        for (int i = 0; i < balls.length; i++) {

            balls[i] = new Ball(START_X, START_Y);

            balls[i].setAngle(angleSlider.getValue());

            balls[i].setVelocity(velocitySlider.getValue());

            balls[i].getArrow().setVisible(false);

            getChildren().addAll(balls[i].getNodes());
        }

        balls[balls.length - 1].getArrow().setVisible(true);
    }

    /**
     * Creates a platform beneath a cup.
     * The platform's height depends on the vertical
     * position of the cup and extends to the ground.
     *
     * @param cup the cup that the platform supports
     * @return the completed platform
     */
    private Rectangle createPlatform(Cup cup) {

        double x = cup.getLayoutX() + 5;

        double y = cup.getLayoutY() + 120;

        double platformHeight = GROUND - y;

        Rectangle platform = new Rectangle(
                x,
                y,
                90,
                platformHeight
        );

        platform.setFill(new LinearGradient(
                0, 0, 1, 0,
                true,
                CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#6e482e")),
                new Stop(0.5, Color.web("#aa7c52")),
                new Stop(1, Color.web("#765034"))
        ));

        platform.setStroke(Color.web("#b18b65"));

        return platform;
    }

    /**
     * Calculates the current ball's trajectory and checks
     * for collisions with cups, platforms, the ground,
     * and the horizontal boundaries of the screen.
     *
     * Updates the remaining attempts and cups after
     * each shot.
     *
     * Checks whether the level has been completed or
     * failed once the ball animation finishes.
     *
     * If the level is still ongoing, the controls are
     * re-enabled and the next ball is prepared.
     */
    private void shoot() {

        Ball currentBall = balls[level.getAttemptsRemaining() -1];
        currentBall.setAngle(angleSlider.getValue());
        currentBall.setVelocity(velocitySlider.getValue());
        currentBall.getArrow().setVisible(false);
        int initialScore = level.getRemainingUnscoredCups();

        shootButton.setDisable(true);
        angleSlider.setDisable(true);
        velocitySlider.setDisable(true);

        boolean collision = false;

        int steps = 0;

        while (!collision && steps < 200) {
            currentBall.nextPosition();
            steps++;

            double ballX = currentBall.getSimX();
            double ballY = currentBall.getSimY();
            double radius = currentBall.getCircle().getRadius();

            for (HitBox hitbox : allHitBoxes) {
                if (hitbox.IsColliding(ballX, ballY, radius)) {
                    collision = true;
                    break;
                }
            }

            if (!collision) {
                for (Rectangle platform : platforms) {
                    if (isPlatformColliding(platform, ballX, ballY, radius)) {
                        collision = true;
                        break;
                    }
                }
            }
            if (ballY + radius >= GROUND) {
                collision = true;

            }
            if (ballX - radius > WIDTH || ballX + radius < 0) {
                collision = true;
                System.out.println("Ball left the screen!");
            }
        }

        currentBall.play();
        level.attemptMade();
        attemptLabel.setText(String.format("%d attempts remaining",level.getAttemptsRemaining()));


        currentBall.getPath().setOnFinished(e -> {
            ballCollisionSound.play();
            if (initialScore != level.getRemainingUnscoredCups()) {
                cupScoredSound.play();
            }


            if (level.getAttemptsRemaining() == 0 || level.getRemainingUnscoredCups() == 0) {
                sceneManager.showResults(level,levelNumber);

                shootButton.setDisable(true);
                angleSlider.setDisable(true);
                velocitySlider.setDisable(true);
            } else {
                shootButton.setDisable(false);
                angleSlider.setDisable(false);
                velocitySlider.setDisable(false);

                // enabling the next ball
                balls[level.getAttemptsRemaining() -1].setVelocity(velocitySlider.getValue());
                balls[level.getAttemptsRemaining() -1].setAngle(angleSlider.getValue());
                balls[level.getAttemptsRemaining() -1].getArrow().setVisible(true);
            }

            remainingCupsLabel.setText(String.format("%d cups remaining", level.getRemainingUnscoredCups()));
            currentBall.getPathVisualizer().setVisible(true);
        });
    }

    /**
     * Determines whether the ball is colliding
     * with the platform.
     *
     * Finds the closest point on the platform to the
     * center of the ball and compares the squared distance
     * between these points to the squared radius.
     *
     * @param platform the platform being checked
     * @param ballX the horizontal position of the ball's center
     * @param ballY the vertical position of the ball's center
     * @param radius the radius of the ball
     * @return true if the ball touches or overlaps the platform,
     *         otherwise false
     */
    private boolean isPlatformColliding(
            Rectangle platform,
            double ballX,
            double ballY,
            double radius) {

        double left = platform.getX();

        double right = left + platform.getWidth();

        double top = platform.getY();

        double bottom = top + platform.getHeight();

        double closestX =
                Math.max(left, Math.min(ballX, right));

        double closestY =
                Math.max(top, Math.min(ballY, bottom));

        double distanceX = ballX - closestX;

        double distanceY = ballY - closestY;

        return distanceX * distanceX +
                distanceY * distanceY <= radius * radius;
    }

    /**
     * Creates the top bar displaying the current
     * level number and level name.
     */
    private void createTopBar() {

        Label levelLabel = new Label(
                "LEVEL " + levelNumber
        );

        levelLabel.setStyle(
                "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label levelName = new Label(
                level.getLevelName(levelNumber)
        );

        levelName.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-text-fill: white;"
        );

        HBox topBar = new HBox(20);

        topBar.setAlignment(Pos.CENTER);

        topBar.setPrefWidth(WIDTH);

        topBar.setLayoutY(15);

        topBar.getChildren().addAll(
                levelLabel,
                levelName
        );

        getChildren().add(topBar);
    }

    /**
     * Creates the gameplay control panel containing
     * the launch angle slider, initial velocity slider,
     * remaining attempts, remaining cups,
     * shoot button and main menu button.
     */
    private void createControls() {

        Label controlsTitle = new Label("GAME CONTROLS");

        controlsTitle.setStyle(
                "-fx-font-size: 24px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label angleLabel = new Label("Launch Angle: 55°");

        angleLabel.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;"
        );

        angleSlider.valueProperty().addListener(
                (observable, oldValue, newValue) -> {

                    balls[level.getAttemptsRemaining() - 1]
                            .setAngle((double) newValue);

                    angleLabel.setText(
                            String.format(
                                    "Launch Angle: %.1f°",
                                    newValue.doubleValue()
                            )
                    );
                }
        );

        Label velocityLabel =
                new Label("Initial Velocity: 165");

        velocityLabel.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;"
        );

        velocitySlider.valueProperty().addListener(
                (observable, oldValue, newValue) -> {

                    balls[level.getAttemptsRemaining() - 1]
                            .setVelocity((double) newValue);

                    velocityLabel.setText(
                            String.format(
                                    "Initial Velocity: %.1f",
                                    newValue.doubleValue()
                            )
                    );
                }
        );

        shootButton = new Button("SHOOT");

        shootButton.setPrefSize(240, 45);

        shootButton.setStyle(
                "-fx-background-color: crimson;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;"
        );

        shootButton.setOnAction(e ->  {
            buttonClickSound.play();
            shoot();
        });

        mainMenuButton = new Button("MAIN MENU");

        mainMenuButton.setPrefSize(240, 45);

        mainMenuButton.setOnAction(e -> {
                    buttonClickSound.play();
                    sceneManager.showStartMenu();
                });

        VBox controls = new VBox(20);

        controls.setAlignment(Pos.CENTER);

        controls.setPadding(new Insets(20));

        controls.setPrefSize(300, HEIGHT);

        controls.setLayoutX(WIDTH);

        controls.setStyle(
                "-fx-background-color: #202824;"
        );

        controls.getChildren().addAll(
                controlsTitle,
                angleLabel,
                angleSlider,
                velocityLabel,
                velocitySlider,
                attemptLabel,
                remainingCupsLabel,
                shootButton,
                mainMenuButton
        );

        getChildren().add(controls);
    }

    /**
     * Determines whether the player has completed the level
     * or has run out of attempts.
     *
     * Displays the results screen if either condition
     * has been satisfied.
     *
     * @return true if the level has ended, otherwise false
     */

}