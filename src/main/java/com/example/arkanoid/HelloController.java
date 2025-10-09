//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.arkanoid;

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
    private GraphicsContext gc;
    private double ballDX = (double)0.0F;
    private double ballDY = (double)0.0F;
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
    private final double BALL_SPEED = (double)10.0F;
    private final double SCENE_WIDTH = (double)520.0F;
    private final double SCENE_HEIGHT = (double)800.0F;

    @FXML
    public void initialize() {
        this.gc = this.gameCanvas.getGraphicsContext2D();
        this.paddleX = this.paddle.getLayoutX();
        this.paddleY = this.paddle.getLayoutY();
        this.playingScene.setOnMouseMoved(this::movePaddleMouse);
        this.playingScene.setOnMouseDragged(this::movePaddleMouse);
        this.playingScene.setOnMouseClicked(this::releaseBall);
        this.playingScene.setFocusTraversable(false);
        this.livesLabel.setText("Lives: " + this.lives);
        this.scoreLabel.setText("Score: " + this.score);
        this.restartButton.setDisable(true);
        this.quitButton.setDisable(true);
        this.gameOverScene.setVisible(false);
        this.enterScoreScene.setVisible(false);
        this.loadScores();
    }

    @FXML
    private void playButtonAction() {
        this.startGame();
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
        this.livesLabel.setText("Lives: " + this.lives);
        this.paddle.setLayoutX((double)210.0F);
        this.paddleX = (double)210.0F;
        this.ship = new Ship(this.paddleX, this.paddleY, "small", 5);
        this.ballReleased = false;
        this.ball.setLayoutX(this.paddleX + this.paddle.getWidth() / (double)2.0F);
        this.ball.setLayoutY(this.paddleY - this.ball.getRadius() - (double)10.0F);
        this.brickList.clear();
        this.generateWalls(this.round);
        this.menuScene.setVisible(false);
        this.helpScene.setVisible(false);
        this.scoresScene.setVisible(false);
        this.playingScene.setVisible(true);
        this.gameOverScene.setVisible(false);
        this.enterScoreScene.setVisible(false);
        this.restartButton.setDisable(true);
        this.quitButton.setDisable(true);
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

        for(Score s : this.scoreList) {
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
        double wallWidth = (double)40.0F;
        double wallHeight = (double)20.0F;
        double startX = (double)10.0F;
        double startY = (double)50.0F;
        if (stage == 1) {
            String[][] level1 = new String[][]{{"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}, {"empty", "empty", "pink", "pink", "empty", "empty", "empty", "empty", "pink", "pink", "empty", "empty"}, {"empty", "pink", "red", "red", "pink", "empty", "empty", "pink", "red", "red", "pink", "empty"}, {"pink", "red", "red", "red", "red", "pink", "pink", "red", "red", "red", "red", "pink"}, {"pink", "red", "red", "red", "red", "red", "red", "red", "red", "red", "red", "pink"}, {"empty", "pink", "red", "red", "red", "red", "red", "red", "red", "red", "pink", "empty"}, {"empty", "empty", "pink", "red", "red", "red", "red", "red", "red", "pink", "empty", "empty"}, {"empty", "empty", "empty", "pink", "red", "red", "red", "red", "pink", "empty", "empty", "empty"}, {"empty", "empty", "empty", "empty", "pink", "red", "red", "pink", "empty", "empty", "empty", "empty"}, {"empty", "empty", "empty", "empty", "empty", "pink", "pink", "empty", "empty", "empty", "empty", "empty"}, {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}, {"empty", "blue", "blue", "empty", "green", "green", "empty", "yellow", "yellow", "empty", "orange", "orange"}};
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
        }
        else if (stage == 7) {
            String[][] level7 = {{"","","","","silver","silver","silver","silver","","","",""},{"","","","silver","silver","silver","silver","silver","silver","","",""},{"","","silver","silver","gray","gray","gray","gray","silver","silver","",""},{"","silver","gray","gray","gray","black","black","gray","gray","gray","silver",""},{"silver","gray","gray","gray","gray","gray","gray","gray","gray","gray","gray","silver"},{"silver","gray","gray","gray","black","gray","gray","black","gray","gray","gray","silver"},{"silver","gray","gray","gray","gray","gray","gray","gray","gray","gray","gray","silver"},{"silver","gray","gray","gray","gray","gray","gray","gray","gray","gray","gray","silver"},{"silver","gray","gray","gray","black","gray","gray","black","gray","gray","gray","silver"},{"silver","gray","gray","gray","gray","gray","gray","gray","gray","gray","gray","silver"},{"","silver","gray","gray","gray","black","black","gray","gray","gray","silver",""},{"","","silver","gray","gray","gray","gray","gray","gray","silver","",""},{"","","","silver","gray","gray","gray","gray","silver","","",""},{"","","","","silver","gray","gray","silver","","","",""},{"","","","","","silver","silver","","","","",""},{"","","","","","","","","","","",""}};
            this.createBricksFromPattern(level7, startX, startY, wallWidth, wallHeight, stage);
        }




        this.updateBrickGrid();
    }

    private void createBricksFromPattern(String[][] pattern, double startX, double startY, double wallWidth, double wallHeight, int stage) {
        for(int row = 0; row < pattern.length; ++row) {
            for(int col = 0; col < pattern[row].length; ++col) {
                if (!pattern[row][col].equals("empty")) {
                    this.brickList.add(new Wall(startX + (double)col * (wallWidth + (double)2.0F), startY + (double)row * (wallHeight + (double)2.0F), pattern[row][col], stage));
                }
            }
        }

    }

    private void updateBrickGrid() {
        this.brickGrid.getChildren().clear();
        Wall[][] gridMap = new Wall[16][13];

        for(Wall wall : this.brickList) {
            if (!wall.isRemoved) {
                int col = (int)Math.round((wall.x - (double)10.0F) / (double)42.0F);
                int row = (int)Math.round((wall.y - (double)50.0F) / (double)22.0F);
                if (col >= 0 && col < 13 && row >= 0 && row < 16) {
                    gridMap[row][col] = wall;
                }
            }
        }

        for(int row = 0; row < 16; ++row) {
            for(int col = 0; col < 13; ++col) {
                Wall wall = gridMap[row][col];
                if (wall != null && !wall.isRemoved) {
                    Rectangle rect = new Rectangle((double)40.0F, (double)20.0F);
                    rect.setFill(wall.getColor());
                    this.brickGrid.add(rect, col, row);
                } else {
                    Rectangle rect = new Rectangle((double)40.0F, (double)20.0F);
                    rect.setFill(Color.TRANSPARENT);
                    rect.setStroke(Color.TRANSPARENT);
                    this.brickGrid.add(rect, col, row);
                }
            }
        }

    }

    private void movePaddleMouse(MouseEvent event) {
        if (this.gameRunning && !this.gameOver) {
            double mouseX = event.getX();
            this.paddleX = mouseX - this.paddle.getWidth() / (double)2.0F;
            if (this.paddleX < (double)0.0F) {
                this.paddleX = (double)0.0F;
            }

            if (this.paddleX > (double)520.0F - this.paddle.getWidth()) {
                this.paddleX = (double)520.0F - this.paddle.getWidth();
            }

            this.paddle.setLayoutX(this.paddleX);
            this.ship.x = this.paddleX;
            if (!this.ballReleased) {
                this.ball.setLayoutX(this.paddleX + this.paddle.getWidth() / (double)2.0F);
                this.ball.setLayoutY(this.paddleY - this.ball.getRadius() - (double)10.0F);
            }
        }

    }

    private void releaseBall(MouseEvent event) {
        if (this.gameRunning && !this.gameOver && !this.ballReleased) {
            this.ballReleased = true;
            double angle = Math.toRadians((double)45.0F);
            this.ballDX = (double)10.0F * Math.cos(angle);
            this.ballDY = (double)-10.0F * Math.sin(angle);
        }

    }

    private void update() {
        double ballX = this.ball.getLayoutX();
        double ballY = this.ball.getLayoutY();
        if (!this.ballReleased) {
            ballX = this.paddleX + this.paddle.getWidth() / (double)2.0F;
            ballY = this.paddleY - this.ball.getRadius() - (double)10.0F;
            this.ball.setLayoutX(ballX);
            this.ball.setLayoutY(ballY);
        } else {
            Ball gameBall = new Ball(ballX, ballY, this.ballDX, this.ballDY);
            gameBall.update();
            Rect paddleRect = new Rect(this.paddleX, this.paddleY, this.paddle.getWidth(), this.paddle.getHeight());
            gameBall.checkCollisionWithShip(paddleRect);
            gameBall.checkCollisionWithBoundaries((double)0.0F, (double)520.0F, (double)0.0F, (double)800.0F);
            boolean brickHit = false;

            for(int i = this.brickList.size() - 1; i >= 0; --i) {
                Wall wall = (Wall)this.brickList.get(i);
                if (!wall.isRemoved) {
                    boolean wasRemoved = wall.isRemoved;
                    gameBall.checkCollisionWithWall(wall);
                    if (!wasRemoved && wall.isRemoved) {
                        this.score += wall.scoreValue;
                        this.scoreLabel.setText("Score: " + this.score);
                        brickHit = true;
                    }
                }
            }

            if (brickHit) {
                this.updateBrickGrid();
            }

            this.ballDX = gameBall.xSpeed;
            this.ballDY = gameBall.ySpeed;
            ballX = gameBall.x;
            ballY = gameBall.y;
            if (gameBall.isRemoved) {
                --this.lives;
                this.livesLabel.setText("Lives: " + this.lives);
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
                    this.ball.setLayoutX(this.paddleX + this.paddle.getWidth() / (double)2.0F);
                    this.ball.setLayoutY(this.paddleY - this.ball.getRadius() - (double)10.0F);
                    this.ballDX = (double)0.0F;
                    this.ballDY = (double)0.0F;
                }
            } else {
                this.ball.setLayoutX(ballX);
                this.ball.setLayoutY(ballY);
            }
        }

        boolean allDestroyed = true;

        for(Wall w : this.brickList) {
            if (!w.isRemoved) {
                allDestroyed = false;
                break;
            }
        }

        if (allDestroyed) {
            ++this.round;
            if (this.round <= 6) {
                this.generateWalls(this.round);
                this.ballReleased = false;
                this.ball.setLayoutX(this.paddleX + this.paddle.getWidth() / (double)2.0F);
                this.ball.setLayoutY(this.paddleY - this.ball.getRadius() - (double)10.0F);
                this.ballDX = (double)0.0F;
                this.ballDY = (double)0.0F;
            } else {
                this.gameOver = true;
                this.playingScene.setVisible(false);
                this.gameOverScene.setVisible(true);
                this.gameOverScoreLabel.setText("Score: " + this.score + " - You Win! Congratulations!");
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
        this.gc.clearRect((double)0.0F, (double)0.0F, (double)520.0F, (double)800.0F);
        this.gc.setFill(Color.web("#4DB6AC"));
        this.gc.fillRect((double)0.0F, (double)0.0F, (double)520.0F, (double)800.0F);
        this.gc.setFill(Color.web("#26A69A"));
        this.gc.fillRect((double)0.0F, (double)400.0F, (double)520.0F, (double)300.0F);
        this.gc.setFill(Color.web("#00796B"));
        this.gc.fillRect(this.paddleX, this.paddleY, this.paddle.getWidth(), this.paddle.getHeight());
        this.gc.setStroke(Color.web("#004D40"));
        this.gc.setLineWidth((double)2.0F);
        this.gc.strokeRect(this.paddleX, this.paddleY, this.paddle.getWidth(), this.paddle.getHeight());
        this.gc.setFill(Color.web("#B71C1C"));
        this.gc.fillOval(this.ball.getLayoutX() - this.ball.getRadius(), this.ball.getLayoutY() - this.ball.getRadius(), (double)2.0F * this.ball.getRadius(), (double)2.0F * this.ball.getRadius());
        this.gc.setStroke(Color.web("#7F0000"));
        this.gc.setLineWidth((double)1.0F);
        this.gc.strokeOval(this.ball.getLayoutX() - this.ball.getRadius(), this.ball.getLayoutY() - this.ball.getRadius(), (double)2.0F * this.ball.getRadius(), (double)2.0F * this.ball.getRadius());

        for(Wall wall : this.brickList) {
            if (!wall.isRemoved) {
                this.gc.setFill(wall.getColor());
                GraphicsContext var10000 = this.gc;
                double var10001 = wall.x;
                double var10002 = wall.y;
                Objects.requireNonNull(wall);
                Objects.requireNonNull(wall);
                var10000.fillRect(var10001, var10002, (double)40.0F, (double)20.0F);
                this.gc.setStroke(Color.BLACK);
                this.gc.setLineWidth((double)1.0F);
                var10000 = this.gc;
                var10001 = wall.x;
                var10002 = wall.y;
                Objects.requireNonNull(wall);
                Objects.requireNonNull(wall);
                var10000.strokeRect(var10001, var10002, (double)40.0F, (double)20.0F);
            }
        }

    }

    private void loadScores() {
        this.scoreList.clear();

        String line;
        try (BufferedReader reader = new BufferedReader(new FileReader("High Scores.txt"))) {
            while((line = reader.readLine()) != null) {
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
            for(Score s : this.scoreList) {
                writer.write(s.getString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void checkHighScore() {
        if (this.scoreList.size() >= 10 && this.currentScore <= ((Score)this.scoreList.get(this.scoreList.size() - 1)).totalScore) {
            this.showMenu();
        } else {
            this.gameOverScene.setVisible(false);
            this.enterScoreScene.setVisible(true);
        }

    }
}
//????
