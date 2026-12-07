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
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;


public class GameView extends Pane {
    private final int WIDTH = 700;
    private final int HEIGHT = 700;
    private final int GROUND = 690;

    private final int START_X = 100;
    private final int START_Y = 500;

    private Ball ball;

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





    /**
     * Constructor that initializes the gameplay screen,
     * creates the background, loads the selected level,
     * and automatically launches the ball after one second (for now).
     *
     * @param sceneManager the class object that is responsible for switching
     *                     between game screens
     * @param levelNumber the selected level number
     */
    public GameView(SceneManager sceneManager,
                    int levelNumber) {

        this.sceneManager = sceneManager;

        this.levelNumber = levelNumber;

        level = new Level();

        setPrefSize(1000, HEIGHT);

        setClip(new Rectangle(1000, HEIGHT));

        createBackground();

        loadLevel();

        createTopBar();

        createControls();

        createBall();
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
     * supporting platforms, and collision hitboxes.
     *
     * Collects the hitboxes from every cup into a single
     * array to simplify collision detection.
     */
    private void loadLevel() {

        level.createLevel(levelNumber);

        cups = level.getCups();
        platforms = new Rectangle[cups.length];

        allHitBoxes = new HitBox[cups.length * 3];

        int index = 0;

        for (int i = 0; i < cups.length; i++) {

            platforms[i] = createPlatform(cups[i]);

            getChildren().add(platforms[i]);

            for (HitBox hitbox : cups[i].getHitBoxes()) {

                allHitBoxes[index] = hitbox;

                index++;
            }
        }

        getChildren().addAll(cups);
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
     * Creates the ball at its initial position using
     * the velocity and launch angle selected by user
     *
     * Removes the previous ball and clears its animation
     * before creating a new one.
     */
    private void createBall() {

        Ball.getPath().stop();

        Ball.getPath().getChildren().clear();

        Ball.getPath().setOnFinished(null);


        if (ball != null) {

            getChildren().remove(ball.getCircle());
        }


        double velocity = velocitySlider.getValue();

        double angle = angleSlider.getValue();

        ball = new Ball(
                START_X,
                START_Y,
                velocity,
                angle
        );

        getChildren().add(ball.getCircle());
    }

    /**
     * Calculates the ball's trajectory and checks for
     * collisions with cups, platforms, the ground,
     * and the horizontal boundaries of the screen.
     *
     * A scoring collision is only accepted when the ball
     * is moving downward through a scoring hitbox.
     *
     * The simulation stops when a collision is detected
     * or when the maximum number of simulation steps
     * has been reached.
     *
     * Plays the calculated ball animation after completing
     * the trajectory calculations.
     *
     * this class is subject to change as the game controls get added
     */
    private void shoot() {

        createBall();


        shootButton.setDisable(true);

        angleSlider.setDisable(true);

        velocitySlider.setDisable(true);

        boolean collision = false;

        boolean scoringEnabled = false;

        int steps = 0;

        while (!collision && steps < 200) {

            double previousY = ball.getSimY();

            ball.nextPosition();

            steps++;

            double ballX = ball.getSimX();

            double ballY = ball.getSimY();

            double radius = ball.getCircle().getRadius();


            for (HitBox hitbox : allHitBoxes) {

                if (hitbox.Iscolliding(ballX, ballY, radius)) {

                    if (hitbox.isScoring()) {

                        if (ballY > previousY) {

                            scoringEnabled = true;

                            collision = true;

                            System.out.println("Cup scored!");

                            break;
                        }

                    } else {

                        collision = true;

                        System.out.println("Ball hit cup wall!");

                        break;
                    }
                }
            }


            if (!collision) {

                for (Rectangle platform : platforms) {

                    if (isPlatformColliding(
                            platform,
                            ballX,
                            ballY,
                            radius)) {

                        collision = true;

                        System.out.println("Ball hit platform!");

                        break;
                    }
                }
            }


            if (ballY + radius >= GROUND) {

                collision = true;

                System.out.println("Ball hit ground!");
            }


            if (ballX - radius > WIDTH || ballX + radius < 0) {

                collision = true;

                System.out.println("Ball left the screen!");
            }
        }

        System.out.println(
                "Scoring enabled: " + scoringEnabled
        );


        Ball.getPath().setOnFinished(e -> {

            shootButton.setDisable(false);

            angleSlider.setDisable(false);

            velocitySlider.setDisable(false);
        });

        ball.play();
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

        double closestX = Math.max(left, Math.min(ballX, right));

        double closestY = Math.max(top, Math.min(ballY, bottom));

        double distanceX = ballX - closestX;

        double distanceY = ballY - closestY;

        return distanceX * distanceX + distanceY * distanceY <= radius * radius;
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

        angleSlider = new Slider(0, 90, 55);

        angleSlider.setShowTickLabels(true);

        angleSlider.setShowTickMarks(true);

        angleSlider.setMajorTickUnit(15);


        angleSlider.valueProperty().addListener(
                (observable, oldValue, newValue) -> {

                    angleLabel.setText(
                            String.format(
                                    "Launch Angle: %.1f°",
                                    newValue.doubleValue()
                            )
                    );
                }
        );


        Label velocityLabel = new Label("Initial Velocity: 165");

        velocityLabel.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;"
        );

        velocitySlider = new Slider(50, 300, 165);

        velocitySlider.setShowTickLabels(true);

        velocitySlider.setShowTickMarks(true);

        velocitySlider.setMajorTickUnit(50);


        velocitySlider.valueProperty().addListener(
                (observable, oldValue, newValue) -> {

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

        shootButton.setOnAction(e -> shoot());


        mainMenuButton = new Button("MAIN MENU");

        mainMenuButton.setPrefSize(240, 45);

        mainMenuButton.setOnAction(e ->
                sceneManager.showStartMenu());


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
                shootButton,
                mainMenuButton
        );

        getChildren().add(controls);
    }



}
