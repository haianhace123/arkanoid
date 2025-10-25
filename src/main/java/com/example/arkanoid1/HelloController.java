package com.example.arkanoid1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.jetbrains.annotations.NotNull;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.effect.ColorAdjust;


public class HelloController {
    @FXML
    private AnchorPane menuScene;
    @FXML
    private AnchorPane helpScene;
    @FXML
    private AnchorPane scoresScene;
    @FXML
    private AnchorPane playingScene;
    @FXML
    private AnchorPane gameOverScene;
    @FXML
    private AnchorPane enterScoreScene;
    @FXML
    private Canvas gameCanvas;
    @FXML
    private Label scoreLabel;
    @FXML
    private Label livesLabel;
    @FXML
    private Button playButton;
    @FXML
    private Button helpButton;
    @FXML
    private Button scoresButton;
    @FXML
    private Button returnButton1;
    @FXML
    private Button returnButton2;
    @FXML
    private Button restartButton;
    @FXML
    private Button quitButton;
    @FXML
    private Label gameOverScoreLabel;
    @FXML
    private Rectangle paddle;
    @FXML
    private Circle ball;
    @FXML
    private GridPane brickGrid;
    @FXML
    private VBox scoresVBox;
    @FXML
    private TextField nameTextField;
    @FXML
    private Button confirmButton;
    @FXML
    private Button pauseButton;
    @FXML
    private AnchorPane pauseMenu;
    @FXML
    private Button resumeButton;
    @FXML
    private Button pauseQuitButton;
    @FXML
    private ImageView pauseIcon;
    @FXML
    private Label levelTransitionLabel;
    private boolean isTransitioning = false;
    private boolean isPaused = false;


    @FXML
    private void pauseGame() {
        if (gameLoop != null && !isPaused) {
            gameLoop.stop();
            isPaused = true;
            pauseMenu.setVisible(true);
            GaussianBlur blur = new GaussianBlur(10);
            ColorAdjust darken = new ColorAdjust();
            darken.setBrightness(-0.3);
            blur.setInput(darken);
            gameCanvas.setEffect(blur);
        }
    }

    @FXML
    private void resumeGame() {
        if (gameLoop != null && isPaused) {
            gameLoop.start();
            isPaused = false;
            pauseMenu.setVisible(false);
            gameCanvas.setEffect(null);
        }
    }
    @FXML
    private void backToMainMenu() {
        pauseMenu.setVisible(false);
        playingScene.setVisible(false);
        menuScene.setVisible(true);
        isPaused = false;
        if (gameLoop != null) gameLoop.stop();
        gameCanvas.setOpacity(1.0);
    }
    @FXML
    private ImageView thunderEffect;

    private void showThunderEffect(Runnable afterEffect) {
        try {
            thunderEffect.setImage(new Image(getClass().getResource(
                    "/com/example/arkanoid1/images/thunder.gif").toExternalForm()));
        } catch (Exception e) {
            System.out.println("Không tìm thấy thunder.gif");
            afterEffect.run();
            return;
        }

        thunderEffect.setVisible(true);
        thunderEffect.setOpacity(0);

        levelTransitionLabel.setText("LEVEL " + this.round);
        levelTransitionLabel.setVisible(true);
        levelTransitionLabel.setOpacity(0);

        javafx.animation.FadeTransition fadeInThunder = new javafx.animation.FadeTransition(javafx.util.Duration.millis(200), thunderEffect);
        fadeInThunder.setFromValue(0);
        fadeInThunder.setToValue(1);

        javafx.animation.FadeTransition fadeOutThunder = new javafx.animation.FadeTransition(javafx.util.Duration.millis(400), thunderEffect);
        fadeOutThunder.setFromValue(1);
        fadeOutThunder.setToValue(0);
        fadeOutThunder.setDelay(javafx.util.Duration.millis(300));

        javafx.animation.FadeTransition fadeInText = new javafx.animation.FadeTransition(javafx.util.Duration.millis(200), levelTransitionLabel);
        fadeInText.setFromValue(0);
        fadeInText.setToValue(1);

        javafx.animation.FadeTransition fadeOutText = new javafx.animation.FadeTransition(javafx.util.Duration.millis(400), levelTransitionLabel);
        fadeOutText.setFromValue(1);
        fadeOutText.setToValue(0);
        fadeOutText.setDelay(javafx.util.Duration.millis(300));

        fadeInThunder.setOnFinished(e -> {
            fadeInText.play();
            fadeOutThunder.play();
            fadeOutText.play();
        });

        fadeOutThunder.setOnFinished(e -> {
            thunderEffect.setVisible(false);
            levelTransitionLabel.setVisible(false);
            if (afterEffect != null) afterEffect.run();
        });

        fadeInThunder.play();
    }



    private long lastDamageTime = 0;
    private GraphicsContext gc;
    private double ballDX = (double) 0.0F;
    private double ballDY = (double) 0.0F;
    private double paddleX;
    private double paddleY;
    private int score = 0;
    private int round = 1;
    private int lives = 3;
    private boolean gameOver = true;
    private boolean gameRunning = false;
    private boolean ballReleased = false;
    private AnimationTimer gameLoop;
    private ArrayList<Wall> brickList = new ArrayList();
    private ArrayList<Score> scoreList = new ArrayList();
    private ScoreComparator comparator = new ScoreComparator();
    private int currentScore;
    private int currentRound;
    private Ship ship;
    private ArrayList<ExplosionEffect> explosionEffects = new ArrayList();
    private ArrayList<StarParticle> starParticles = new ArrayList();
    private long lastStarTime = 0L;
    private final double BALL_SPEED = (double) 10.0F;
    private final double SCENE_WIDTH = (double) 520.0F;
    private final double SCENE_HEIGHT = (double) 700.0F;
    private ArrayList<Item> itemList = new ArrayList<>();


    @FXML
    public void initialize() {
        this.gc = this.gameCanvas.getGraphicsContext2D();
        this.paddleX = this.paddle.getLayoutX();
        this.paddleY = this.paddle.getLayoutY();
        this.playingScene.setOnMouseMoved(this::movePaddleMouse);
        this.playingScene.setOnMouseClicked(this::releaseBall);
        this.playingScene.setOnMouseDragged(this::movePaddleMouse);
        this.playingScene.setFocusTraversable(false);
        this.livesLabel.setText("Shields: " + this.lives);
        this.scoreLabel.setText("Score: " + this.score);
        this.restartButton.setDisable(true);
        this.quitButton.setDisable(true);
        this.gameOverScene.setVisible(false);
        this.enterScoreScene.setVisible(false);
        this.loadScores();
        this.initializeStarParticles();

        Image bgImage = new Image(Objects.requireNonNull(
                getClass().getResource("/com/example/arkanoid1/images/menuBackground.gif")).toExternalForm()
        );
        ImageView bgView = new ImageView(bgImage);
        bgView.fitWidthProperty().bind(menuScene.widthProperty());
        bgView.fitHeightProperty().bind(menuScene.heightProperty());
        bgView.setPreserveRatio(false);
        bgView.setOpacity(0.9);
        menuScene.getChildren().add(0, bgView);
        try {
            Image pauseImg = new Image(getClass().getResource("/com/example/arkanoid1/images/pause.png").toExternalForm());
            pauseIcon.setImage(pauseImg);
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải ảnh pause.jpg: " + e.getMessage());
        }

    }

    @FXML
    private void playButtonAction() {
        this.startGame();
        showThunderEffect(() -> {
            menuScene.setVisible(false);
            playingScene.setVisible(true);
        });
    }

    @FXML
    private void helpButtonAction() {
        this.showHelp();
    }

    @FXML
    private void scoresButtonAction() {
        this.showScores();
    }

    @FXML
    private void returnButton1Action() {
        this.showMenu();
    }

    @FXML
    private void returnButton2Action() {
        this.showMenu();
    }

    @FXML
    private void restartGame() {
        this.startGame();
    }

    @FXML
    private void quitGame() {
        System.exit(0);
    }

    @FXML
    private void confirmName() {
        String userName = this.nameTextField.getText();
        if (!userName.isEmpty()) {
            Score newScore = new Score(userName + "," + this.currentRound + "," + this.currentScore);
            this.scoreList.add(newScore);
            Collections.sort(this.scoreList, this.comparator);
            if (this.scoreList.size() > 10) {
                this.scoreList.remove(this.scoreList.size() - 1);
            }

            this.saveScores();
            this.showMenu();
            this.nameTextField.clear();
        }

    }

    private void initializeStarParticles() {
        this.starParticles.clear();

        for (int i = 0; i < 100; ++i) {
            this.starParticles.add(new StarParticle((double) 520.0F, (double) 700.0F));
        }

    }

    private void startGame() {
        if (this.gameLoop != null) {
            this.gameLoop.stop();
        }

        this.gameRunning = true;
        this.gameOver = false;
        this.score = 0;
        this.round = 1;
        this.lives = 3;
        this.scoreLabel.setText("Score: " + this.score);
        this.livesLabel.setText("Shields: " + this.lives);
        this.paddle.setLayoutX((double) 210.0F);
        this.paddleX = (double) 210.0F;
        this.ship = new Ship(this.paddleX, this.paddleY, "small", 5);
        this.ballReleased = false;
        this.ball.setLayoutX(this.paddleX + this.paddle.getWidth() / (double) 2.0F);
        this.ball.setLayoutY(this.paddleY - this.ball.getRadius() - (double) 10.0F);
        this.brickList.clear();
        this.explosionEffects.clear();
        this.itemList.clear();
        this.itemList.clear();
        this.generateWalls(this.round);
        this.menuScene.setVisible(false);
        this.helpScene.setVisible(false);
        this.scoresScene.setVisible(false);
        this.playingScene.setVisible(true);
        this.gameOverScene.setVisible(false);
        this.enterScoreScene.setVisible(false);
        this.restartButton.setDisable(true);
        this.quitButton.setDisable(true);
        pauseMenu.setVisible(false);
        isPaused = false;
        this.startGameLoop();
        this.playingScene.requestFocus();
    }

    private void showMenu() {
        this.menuScene.setVisible(true);
        this.helpScene.setVisible(false);
        this.scoresScene.setVisible(false);
        this.playingScene.setVisible(false);
        this.gameOverScene.setVisible(false);
        this.enterScoreScene.setVisible(false);
    }

    private void showHelp() {
        this.menuScene.setVisible(false);
        this.helpScene.setVisible(true);
        this.scoresScene.setVisible(false);
        this.playingScene.setVisible(false);
        this.gameOverScene.setVisible(false);
        this.enterScoreScene.setVisible(false);
    }

    private void showScores() {
        this.scoresVBox.getChildren().clear();

        for (Score s : this.scoreList) {
            Label label = new Label(s.getDisplayString());
            label.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
            this.scoresVBox.getChildren().add(label);
        }

        this.menuScene.setVisible(false);
        this.helpScene.setVisible(false);
        this.scoresScene.setVisible(true);
        this.playingScene.setVisible(false);
        this.gameOverScene.setVisible(false);
        this.enterScoreScene.setVisible(false);
    }

    private void startGameLoop() {
        if (this.gameLoop != null) {
            this.gameLoop.stop();
        }

        this.gameLoop = new AnimationTimer() {
            {
                Objects.requireNonNull(HelloController.this);
            }

            public void handle(long now) {
                if (!HelloController.this.gameOver) {
                    HelloController.this.update();
                    HelloController.this.render();
                }

            }
        };
        this.gameLoop.start();
    }

    private void generateWalls(int stage) {
        this.brickList.clear();
        double wallWidth = (double) 40.0F;
        double wallHeight = (double) 20.0F;
        double startX = (double) 10.0F;
        double startY = (double) 50.0F;

        if (stage == 1) {
            String[][] level1 = new String[][]{{"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}, {"empty", "empty", "pink", "pink", "empty", "empty", "empty", "empty", "pink", "rainbow", "empty", "empty"}, {"empty", "pink", "red", "red", "pink", "empty", "empty", "rainbow", "red", "red", "pink", "empty"}, {"pink", "red", "red", "red", "red", "pink", "pink", "red", "red", "red", "red", "pink"}, {"pink", "red", "red", "red", "red", "red", "red", "red", "red", "red", "red", "pink"}, {"empty", "pink", "red", "red", "red", "red", "red", "red", "red", "red", "pink", "empty"}, {"empty", "empty", "pink", "red", "red", "red", "red", "rainbow", "red", "pink", "empty", "empty"}, {"empty", "empty", "empty", "pink", "red", "red", "red", "red", "pink", "empty", "empty", "empty"}, {"empty", "empty", "empty", "empty", "pink", "red", "red", "pink", "empty", "empty", "empty", "empty"}, {"empty", "empty", "empty", "empty", "empty", "pink", "pink", "empty", "empty", "empty", "empty", "empty"}, {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}, {"empty", "blue", "blue", "empty", "green", "green", "empty", "yellow", "yellow", "empty", "orange", "rainbow"}};
            this.createBricksFromPattern(level1, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 2) {
            String[][] level2 = new String[][]{{"empty", "empty", "empty", "red", "red", "red", "red", "red", "red", "empty", "empty", "empty"}, {"empty", "empty", "red", "orange", "orange", "orange", "orange", "orange", "orange", "red", "empty", "empty"}, {"empty", "red", "orange", "yellow", "yellow", "yellow", "yellow", "yellow", "yellow", "orange", "red", "empty"}, {"red", "orange", "yellow", "green", "green", "green", "green", "green", "green", "yellow", "orange", "red"}, {"red", "orange", "yellow", "green", "blue", "blue", "blue", "blue", "green", "yellow", "orange", "red"}, {"red", "orange", "yellow", "green", "blue", "pink", "pink", "blue", "green", "yellow", "orange", "red"}, {"red", "orange", "yellow", "green", "blue", "pink", "pink", "blue", "green", "yellow", "orange", "red"}, {"red", "orange", "yellow", "green", "blue", "blue", "blue", "blue", "green", "yellow", "orange", "red"}, {"red", "orange", "yellow", "green", "green", "green", "green", "green", "green", "yellow", "orange", "red"}, {"empty", "red", "orange", "yellow", "yellow", "yellow", "yellow", "yellow", "yellow", "orange", "red", "empty"}, {"empty", "empty", "red", "orange", "orange", "orange", "orange", "orange", "orange", "red", "empty", "empty"}, {"empty", "empty", "empty", "red", "red", "red", "red", "red", "red", "empty", "empty", "empty"}};
            this.createBricksFromPattern(level2, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 3) {
            String[][] level3 = new String[][]{{"silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver"}, {"red", "red", "red", "empty", "empty", "empty", "empty", "empty", "empty", "red", "red", "red"}, {"orange", "orange", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "orange", "orange"}, {"yellow", "empty", "empty", "empty", "silver", "silver", "silver", "silver", "empty", "empty", "empty", "yellow"}, {"green", "empty", "empty", "silver", "blue", "blue", "blue", "blue", "silver", "empty", "empty", "green"}, {"blue", "empty", "empty", "silver", "blue", "pink", "pink", "blue", "silver", "empty", "empty", "blue"}, {"blue", "empty", "empty", "silver", "blue", "pink", "pink", "blue", "silver", "empty", "empty", "blue"}, {"green", "empty", "empty", "silver", "blue", "blue", "blue", "blue", "silver", "empty", "empty", "green"}, {"yellow", "empty", "empty", "empty", "silver", "silver", "silver", "silver", "empty", "empty", "empty", "yellow"}, {"orange", "orange", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "orange", "orange"}, {"red", "red", "red", "empty", "empty", "empty", "empty", "empty", "empty", "red", "red", "red"}, {"silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver", "silver"}};
            this.createBricksFromPattern(level3, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 4) {
            String[][] level4 = new String[][]{{"red", "red", "red", "red", "red", "red", "red", "red", "red", "red", "red", "red"}, {"red", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "red"}, {"red", "empty", "orange", "orange", "orange", "empty", "empty", "yellow", "yellow", "yellow", "empty", "red"}, {"red", "empty", "orange", "empty", "orange", "empty", "empty", "yellow", "empty", "yellow", "empty", "red"}, {"red", "empty", "orange", "orange", "orange", "empty", "empty", "yellow", "yellow", "yellow", "empty", "red"}, {"red", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "red"}, {"red", "empty", "empty", "green", "green", "green", "green", "green", "green", "empty", "empty", "red"}, {"red", "empty", "empty", "green", "empty", "empty", "empty", "empty", "green", "empty", "empty", "red"}, {"red", "empty", "empty", "green", "green", "green", "green", "green", "green", "empty", "empty", "red"}, {"red", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "red"}, {"red", "empty", "blue", "blue", "blue", "empty", "empty", "pink", "pink", "pink", "empty", "red"}, {"red", "red", "red", "red", "red", "red", "red", "red", "red", "red", "red", "red"}};
            this.createBricksFromPattern(level4, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 5) {
            String[][] level5 = new String[][]{{"silver", "red", "silver", "orange", "silver", "yellow", "silver", "green", "silver", "blue", "silver", "pink"}, {"red", "silver", "orange", "silver", "yellow", "silver", "green", "silver", "blue", "silver", "pink", "silver"}, {"silver", "orange", "silver", "yellow", "silver", "green", "silver", "blue", "silver", "pink", "silver", "red"}, {"orange", "silver", "yellow", "silver", "green", "silver", "blue", "silver", "pink", "silver", "red", "silver"}, {"silver", "yellow", "silver", "green", "silver", "blue", "silver", "pink", "silver", "red", "silver", "orange"}, {"yellow", "silver", "green", "silver", "blue", "silver", "pink", "silver", "red", "silver", "orange", "silver"}, {"silver", "green", "silver", "blue", "silver", "pink", "silver", "red", "silver", "orange", "silver", "yellow"}, {"green", "silver", "blue", "silver", "pink", "silver", "red", "silver", "orange", "silver", "yellow", "silver"}, {"silver", "blue", "silver", "pink", "silver", "red", "silver", "orange", "silver", "yellow", "silver", "green"}, {"blue", "silver", "pink", "silver", "red", "silver", "orange", "silver", "yellow", "silver", "green", "silver"}, {"silver", "pink", "silver", "red", "silver", "orange", "silver", "yellow", "silver", "green", "silver", "blue"}, {"pink", "silver", "red", "silver", "orange", "silver", "yellow", "silver", "green", "silver", "blue", "silver"}};
            this.createBricksFromPattern(level5, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 6) {
            String[][] level6 = new String[][]{{"empty", "empty", "empty", "empty", "silver", "silver", "silver", "silver", "empty", "empty", "empty", "empty"}, {"empty", "empty", "empty", "silver", "red", "red", "red", "red", "silver", "empty", "empty", "empty"}, {"empty", "empty", "silver", "red", "orange", "orange", "orange", "orange", "red", "silver", "empty", "empty"}, {"empty", "silver", "red", "orange", "yellow", "yellow", "yellow", "yellow", "orange", "red", "silver", "empty"}, {"silver", "red", "orange", "yellow", "green", "green", "green", "green", "yellow", "orange", "red", "silver"}, {"silver", "red", "orange", "yellow", "green", "blue", "blue", "green", "yellow", "orange", "red", "silver"}, {"silver", "red", "orange", "yellow", "green", "blue", "blue", "green", "yellow", "orange", "red", "silver"}, {"silver", "red", "orange", "yellow", "green", "green", "green", "green", "yellow", "orange", "red", "silver"}, {"empty", "silver", "red", "orange", "yellow", "yellow", "yellow", "yellow", "orange", "red", "silver", "empty"}, {"empty", "empty", "silver", "red", "orange", "orange", "orange", "orange", "red", "silver", "empty", "empty"}, {"empty", "empty", "empty", "silver", "red", "red", "red", "red", "silver", "empty", "empty", "empty"}, {"empty", "empty", "empty", "empty", "silver", "silver", "silver", "silver", "empty", "empty", "empty", "empty"}, {"empty", "empty", "empty", "silver", "pink", "pink", "pink", "pink", "silver", "empty", "empty", "empty"}, {"empty", "empty", "silver", "pink", "black", "black", "black", "black", "pink", "silver", "empty", "empty"}, {"empty", "silver", "pink", "black", "black", "black", "black", "black", "black", "pink", "silver", "empty"}};
            this.createBricksFromPattern(level6, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 7) {
            String[][] level7 = new String[][]{{"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}, {"red", "red", "red", "empty", "red", "red", "red", "red", "empty", "red", "red", "red"}, {"red", "empty", "empty", "empty", "red", "empty", "empty", "red", "empty", "empty", "empty", "red"}, {"red", "empty", "empty", "empty", "red", "empty", "empty", "red", "empty", "empty", "empty", "red"}, {"red", "empty", "empty", "empty", "red", "empty", "empty", "red", "empty", "empty", "empty", "red"}, {"red", "empty", "empty", "empty", "red", "red", "red", "red", "empty", "empty", "empty", "red"}, {"red", "empty", "empty", "empty", "red", "empty", "empty", "red", "red", "empty", "empty", "red"}, {"red", "red", "red", "empty", "red", "empty", "empty", "empty", "red", "red", "empty", "red"}};
            this.createBricksFromPattern(level7, startX, startY, wallWidth, wallHeight, stage);
        }


        this.updateBrickGrid();
    }

    private void createBricksFromPattern(String[][] pattern, double startX, double startY, double wallWidth, double wallHeight, int stage) {
        for (int row = 0; row < pattern.length; ++row) {
            for (int col = 0; col < pattern[row].length; ++col) {
                if (!pattern[row][col].equals("empty")) {
                    this.brickList.add(new Wall(startX + (double) col * (wallWidth + (double) 2.0F), startY + (double) row * (wallHeight + (double) 2.0F), pattern[row][col], stage));
                }
            }
        }

    }

    private void updateBrickGrid() {
        this.brickGrid.getChildren().clear();
        Wall[][] gridMap = new Wall[16][13];

        for (Wall wall : this.brickList) {
            if (!wall.isRemoved) {
                int col = (int) Math.round((wall.x - (double) 10.0F) / (double) 42.0F);
                int row = (int) Math.round((wall.y - (double) 50.0F) / (double) 22.0F);
                if (col >= 0 && col < 13 && row >= 0 && row < 16) {
                    gridMap[row][col] = wall;
                }
            }
        }

        for (int row = 0; row < 16; ++row) {
            for (int col = 0; col < 13; ++col) {
                Wall wall = gridMap[row][col];
                if (wall != null && !wall.isRemoved) {
                    Rectangle rect = new Rectangle((double) 40.0F, (double) 20.0F);
                    if (wall.wallType.equals("silver")) {
                        rect.setFill(Color.SILVER);
                        rect.setStroke(Color.DARKGRAY);
                    } else if (wall.wallType.equals("black")) {
                        rect.setFill(Color.BLACK);
                        rect.setStroke(Color.DARKRED);
                    } else {
                        rect.setFill(wall.getColor());
                        rect.setStroke(Color.BLACK);
                    }

                    rect.setStrokeWidth((double) 1.0F);
                    this.brickGrid.add(rect, col, row);
                } else {
                    Rectangle rect = new Rectangle((double) 40.0F, (double) 20.0F);
                    rect.setFill(Color.TRANSPARENT);
                    rect.setStroke(Color.TRANSPARENT);
                    this.brickGrid.add(rect, col, row);
                }
            }
        }

    }

    private void movePaddleMouse(MouseEvent event) {
        if (this.gameRunning && !this.gameOver && !this.isPaused) {
            double mouseX = event.getX();
            this.paddleX = mouseX - this.paddle.getWidth() / (double) 2.0F;
            if (this.paddleX < (double) 0.0F) {
                this.paddleX = (double) 0.0F;
            }

            if (this.paddleX > (double) 520.0F - this.paddle.getWidth()) {
                this.paddleX = (double) 520.0F - this.paddle.getWidth();
            }

            this.paddle.setLayoutX(this.paddleX);
            this.ship.x = this.paddleX;
            if (!this.ballReleased) {
                this.ball.setLayoutX(this.paddleX + this.paddle.getWidth() / (double) 2.0F);
                this.ball.setLayoutY(this.paddleY - this.ball.getRadius() - (double) 10.0F);
            }
        }

    }

    private void releaseBall(MouseEvent event) {
        if (this.gameRunning && !this.gameOver && !this.ballReleased && !this.isPaused) {
            this.ballReleased = true;
            double angle = Math.toRadians((double) 45.0F);
            this.ballDX = (double) 10.0F * Math.cos(angle);
            this.ballDY = (double) -10.0F * Math.sin(angle);
        }

    }

    private void update() {
        double ballX = this.ball.getLayoutX();
        double ballY = this.ball.getLayoutY();
        if (!this.ballReleased) {
            ballX = this.paddleX + this.paddle.getWidth() / (double) 2.0F;
            ballY = this.paddleY - this.ball.getRadius() - (double) 10.0F;
            this.ball.setLayoutX(ballX);
            this.ball.setLayoutY(ballY);
        } else {
            Ball gameBall = new Ball(ballX, ballY, this.ballDX, this.ballDY);
            gameBall.update();
            Rect paddleRect = new Rect(this.paddleX, this.paddleY, this.paddle.getWidth(), this.paddle.getHeight());
            gameBall.checkCollisionWithShip(paddleRect);
            gameBall.checkCollisionWithBoundaries((double) 0.0F, (double) 520.0F, (double) 0.0F, (double) 700.0F);
            boolean brickHit = false;

            for (int i = this.brickList.size() - 1; i >= 0; --i) {
                Wall wall = (Wall) this.brickList.get(i);
                if (!wall.isRemoved && !wall.isExploding) {
                    boolean wasRemoved = wall.isRemoved;
                    gameBall.checkCollisionWithWall(wall);
                    if (!wasRemoved && wall.isRemoved) {
                        this.score += wall.scoreValue;
                        this.scoreLabel.setText("Score: " + this.score);
                        brickHit = true;
                        ArrayList var10000 = this.explosionEffects;
                        double var10003 = wall.x;
                        Objects.requireNonNull(wall);
                        var10003 += (double) 40.0F / (double) 2.0F;
                        double var10004 = wall.y;
                        Objects.requireNonNull(wall);
                        var10000.add(new ExplosionEffect(var10003, var10004 + (double) 20.0F / (double) 2.0F));
                    }

                    if (!wasRemoved && wall.isRemoved) {
                        this.score += wall.scoreValue;
                        this.scoreLabel.setText("Score: " + this.score);
                        brickHit = true;
                        this.explosionEffects.add(
                                new ExplosionEffect(wall.x + 20, wall.y + 10)
                        );

                        if (wall.wallType.equals("rainbow")) {
                            double rand = Math.random();
                            if (rand < 0.5)
                                itemList.add(new Item(wall.x + 10, wall.y, "health"));
                            else
                                itemList.add(new Item(wall.x + 10, wall.y, "balls"));
                        }
                    }
                }

                if (wall.isExploding) {
                    wall.updateExplosion();
                }
            }

            if (brickHit) {
                this.updateBrickGrid();
            }

            for (int i = this.explosionEffects.size() - 1; i >= 0; --i) {
                ExplosionEffect explosion = (ExplosionEffect) this.explosionEffects.get(i);
                explosion.update();
                if (explosion.isFinished()) {
                    this.explosionEffects.remove(i);
                }
            }




            this.ballDX = gameBall.xSpeed;
            this.ballDY = gameBall.ySpeed;
            ballX = gameBall.x;
            ballY = gameBall.y;
            if (gameBall.isRemoved) {
                --this.lives;
                lastDamageTime = System.currentTimeMillis();
                this.livesLabel.setText("Shields: " + this.lives);
                if (this.lives <= 0) {
                    this.gameOver = true;
                    this.playingScene.setVisible(false);
                    this.gameOverScene.setVisible(true);
                    this.gameOverScoreLabel.setText("Score: " + this.score);
                    this.currentScore = this.score;
                    this.currentRound = this.round;
                    this.gameLoop.stop();
                    this.restartButton.setDisable(false);
                    this.quitButton.setDisable(false);
                    this.checkHighScore();
                } else {
                    this.ballReleased = false;
                    this.ball.setLayoutX(this.paddleX + this.paddle.getWidth() / (double) 2.0F);
                    this.ball.setLayoutY(this.paddleY - this.ball.getRadius() - (double) 10.0F);
                    this.ballDX = (double) 0.0F;
                    this.ballDY = (double) 0.0F;
                }
            } else {
                this.ball.setLayoutX(ballX);
                this.ball.setLayoutY(ballY);
            }
        }
        for (int i = itemList.size() - 1; i >= 0; i--) {
            Item item = itemList.get(i);
            item.update();

            if (item.intersects(paddleX, paddleY, paddle.getWidth(), paddle.getHeight())) {
                item.deactivate();
                if (item.getType().equals("health")) {
                    lives++;
                    livesLabel.setText("Shields: " + lives);
                }
                itemList.remove(i);
            } else if (item.getY() > SCENE_HEIGHT) {
                itemList.remove(i);
            }
        }

        long currentTime = System.currentTimeMillis();
        if (currentTime - this.lastStarTime > 100L) {
            for (StarParticle star : this.starParticles) {
                if (Math.random() < 0.1) {
                    star.twinkle();
                }
            }

            this.lastStarTime = currentTime;
        }

        boolean allDestroyed = true;

        for (Wall w : this.brickList) {
            if (!w.isRemoved) {
                allDestroyed = false;
                break;
            }
        }

        if (allDestroyed && !isTransitioning) {
            isTransitioning = true;
            ++this.round;
            if (this.round <= 10) {
                this.generateWalls(this.round);
                this.ballReleased = false;
                this.ball.setLayoutX(this.paddleX + this.paddle.getWidth() / (double) 2.0F);
                this.ball.setLayoutY(this.paddleY - this.ball.getRadius() - (double) 10.0F);
                this.ballDX = (double) 0.0F;
                this.ballDY = (double) 0.0F;
                showThunderEffect(() -> {
                isTransitioning = false;
                });
            } else {
                this.gameOver = true;
                this.playingScene.setVisible(false);
                this.gameOverScene.setVisible(true);
                this.gameOverScoreLabel.setText("Score: " + this.score + " - Mission Complete! Congratulations!");
                this.currentScore = this.score;
                this.currentRound = this.round;
                this.gameLoop.stop();
                this.restartButton.setDisable(false);
                this.quitButton.setDisable(false);
                this.checkHighScore();
            }
        }

    }

    private void render() {
        this.gc.setFill(Color.web("#0A0A2A"));
        this.gc.fillRect((double) 0.0F, (double) 0.0F, (double) 520.0F, (double) 700.0F);

        for (StarParticle star : this.starParticles) {
            star.draw(this.gc);
        }

        this.drawSpaceship(this.paddleX, this.paddleY, this.paddle.getWidth(), this.paddle.getHeight());
        this.drawPlasmaBall(this.ball.getLayoutX(), this.ball.getLayoutY(), this.ball.getRadius());

        for (Wall wall : this.brickList) {
            if (!wall.isRemoved && !wall.isExploding) {
                double var10001 = wall.x;
                double var10002 = wall.y;
                Objects.requireNonNull(wall);
                Objects.requireNonNull(wall);
                this.drawEnemyShip(var10001, var10002, (double) 40.0F, (double) 20.0F, wall.wallType);
            }
        }

        for (ExplosionEffect explosion : this.explosionEffects) {
            explosion.draw(this.gc);
        }
        for (Item item : itemList) {
            item.render(gc);
        }

        renderHealthOverlay();

    }

    private void drawSpaceship(double x, double y, double width, double height) {
        this.gc.setFill(Color.web("#4FC3F7"));
        this.gc.fillRect(x, y, width, height);
        this.gc.setFill(Color.web("#FF6D00"));
        this.gc.fillRect(x + width / (double) 4.0F, y + height, width / (double) 2.0F, height / (double) 3.0F);
        this.gc.setFill(Color.web("#80DEEA"));
        this.gc.fillRect(x + width / (double) 3.0F, y - height / (double) 4.0F, width / (double) 3.0F, height / (double) 4.0F);
        this.gc.setStroke(Color.web("#0277BD"));
        this.gc.setLineWidth((double) 2.0F);
        this.gc.strokeRect(x, y, width, height);
    }

    private void drawPlasmaBall(double x, double y, double radius) {
        this.gc.setFill(Color.web("#FF4081"));
        this.gc.fillOval(x - radius, y - radius, (double) 2.0F * radius, (double) 2.0F * radius);
        this.gc.setFill(Color.web("#FF80AB"));
        this.gc.fillOval(x - radius / (double) 2.0F, y - radius / (double) 2.0F, radius, radius);
        this.gc.setStroke(Color.web("#F50057"));
        this.gc.setLineWidth((double) 1.0F);
        this.gc.strokeOval(x - radius - (double) 1.0F, y - radius - (double) 1.0F, (double) 2.0F * radius + (double) 2.0F, (double) 2.0F * radius + (double) 2.0F);
    }

    private void drawEnemyShip(double x, double y, double width, double height, String shipType) {
        Color baseColor = this.getShipColor(shipType);
        Color detailColor = this.getShipDetailColor(shipType);
        if (shipType.equals("rainbow")) {
            double hue = (System.currentTimeMillis() / 10) % 360;
            baseColor = Color.hsb(hue, 1.0, 1.0);
        }
        this.gc.setFill(baseColor);
        this.gc.fillRect(x, y, width, height);
        switch (shipType) {
            case "red":
                this.gc.setFill(detailColor);
                this.gc.fillRect(x + width / (double) 2.0F - (double) 2.0F, y - (double) 5.0F, (double) 4.0F, (double) 5.0F);
                break;
            case "silver":
                this.gc.setFill(detailColor);
                this.gc.fillRect(x + (double) 2.0F, y + (double) 2.0F, width - (double) 4.0F, height - (double) 4.0F);
                break;
            case "black":
                this.gc.setStroke(detailColor);
                this.gc.setLineWidth((double) 1.0F);
                this.gc.strokeLine(x, y, x + width, y + height);
                this.gc.strokeLine(x + width, y, x, y + height);
        }

        this.gc.setStroke(detailColor);
        this.gc.setLineWidth((double) 1.0F);
        this.gc.strokeRect(x, y, width, height);
        this.gc.setFill(Color.web("#E3F2FD"));
        this.gc.fillRect(x + width / (double) 4.0F, y + (double) 2.0F, width / (double) 2.0F, (double) 3.0F);
    }

    private Color getShipColor(@NotNull String shipType) {
        switch (shipType.toLowerCase()) {
            case "red" -> {
                return Color.RED;
            }
            case "orange" -> {
                return Color.ORANGE;
            }
            case "yellow" -> {
                return Color.YELLOW;
            }
            case "green" -> {
                return Color.GREEN;
            }
            case "blue" -> {
                return Color.BLUE;
            }
            case "pink" -> {
                return Color.PINK;
            }
            case "silver" -> {
                return Color.SILVER;
            }
            case "black" -> {
                return Color.BLACK;
            }
            case "rainbow" -> {
                return Color.web("#FF00FF");
            }
            default -> {
                return Color.WHITE;
            }
        }
    }

    private Color getShipDetailColor(String shipType) {
        switch (shipType.toLowerCase()) {
            case "red" -> {
                return Color.DARKRED;
            }
            case "orange" -> {
                return Color.DARKORANGE;
            }
            case "yellow" -> {
                return Color.GOLD;
            }
            case "green" -> {
                return Color.DARKGREEN;
            }
            case "blue" -> {
                return Color.DARKBLUE;
            }
            case "pink" -> {
                return Color.DEEPPINK;
            }
            case "silver" -> {
                return Color.DARKGRAY;
            }
            case "black" -> {
                return Color.DARKRED;
            }
            case "rainbow" -> {
                return Color.web("#800080");
            }
            default -> {
                return Color.GRAY;
            }
        }
    }

    private void loadScores() {
        this.scoreList.clear();

        String line;
        try (BufferedReader reader = new BufferedReader(new FileReader("High Scores.txt"))) {
            while ((line = reader.readLine()) != null) {
                this.scoreList.add(new Score(line));
            }
        } catch (IOException var7) {
            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter("High Scores.txt"));
                writer.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }

        Collections.sort(this.scoreList, this.comparator);
    }

    private void saveScores() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("High Scores.txt"))) {
            for (Score s : this.scoreList) {
                writer.write(s.getString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void checkHighScore() {
        if (this.scoreList.size() >= 10 && this.currentScore <= ((Score) this.scoreList.get(this.scoreList.size() - 1)).totalScore) {
            this.showMenu();
        } else {
            this.gameOverScene.setVisible(false);
            this.enterScoreScene.setVisible(true);
        }

    }

    @FXML
    private void onButtonHover(MouseEvent event) {
        Button button = (Button) event.getSource();
        if (button.getStyle().contains("#27ae60")) {
            button.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        } else if (button.getStyle().contains("#3498db")) {
            button.setStyle("-fx-background-color: #5dade2; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        } else if (button.getStyle().contains("#9b59b6")) {
            button.setStyle("-fx-background-color: #af7ac5; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        }
        button.setScaleX(1.08);
        button.setScaleY(1.08);
    }

    @FXML
    private void onButtonExit(MouseEvent event) {
        Button button = (Button) event.getSource();
        if (button.getId().equals("playButton")) {
            button.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        } else if (button.getId().equals("helpButton")) {
            button.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        } else if (button.getId().equals("scoresButton")) {
            button.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        }
        button.setScaleX(1.0);
        button.setScaleY(1.0);
    }

    private void renderHealthOverlay() {
        long timeSinceDamage = System.currentTimeMillis() - lastDamageTime;

        if (lives == 1) {
            double blink = Math.abs(Math.sin(timeSinceDamage / 300.0));
            double alpha = 0.15 + 0.15 * blink;
            gc.setGlobalAlpha(alpha);
            gc.setFill(Color.RED);
            gc.fillRect(0, 0, SCENE_WIDTH, SCENE_HEIGHT);
            gc.setGlobalAlpha(1.0);

        } else if (timeSinceDamage < 400) {
            double fade = 1.0 - (timeSinceDamage / 400.0);
            gc.setGlobalAlpha(0.3 * fade);
            gc.setFill(Color.RED);
            gc.fillRect(0, 0, SCENE_WIDTH, SCENE_HEIGHT);
            gc.setGlobalAlpha(1.0);
        }
    }



}
