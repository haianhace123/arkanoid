package com.example.arkanoid1;

import java.util.HashSet;
import java.util.Set;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import javafx.util.Duration;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.jetbrains.annotations.NotNull;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.AudioClip;
import java.net.URL;
import java.io.File;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;
import java.util.stream.Collectors;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;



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
    private Button mainMenuButton;
    @FXML
    private Button returnButton2;
    @FXML
    private Label gameOverTitleLabel;
    @FXML
    private Label gameOverScoreLabel;
    @FXML
    private Button gameOverMenuButton;
    @FXML
    private Button loadButton;
    @FXML
    private Button saveButton;
    @FXML
    private AnchorPane settingsScene;
    @FXML
    private Button musicToggleButton;
    @FXML
    private Slider volumeSlider;
    @FXML
    private Button settingsBackButton;
    @FXML
    private Button settingsButton;
    @FXML
    private Button gameOverRestartButton;
    @FXML
    private Rectangle paddle;
    @FXML
    private GridPane brickGrid;
    @FXML
    private VBox scoresVBox;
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
    @FXML
    private ImageView thunderEffect;
    @FXML
    private Label levelLabel;
    @FXML
    private Slider sfxSlider;


    private boolean isGameStarting = false;
    private boolean isTransitioning = false;
    private boolean isPaused = false;
    private long lastDamageTime = 0;
    private GraphicsContext gc;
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
    private final double SCENE_WIDTH = 520.0;
    private final double SCENE_HEIGHT = 700.0;
    private double BALL_SPEED = 5.0;
    protected double BallSpeed1 = BALL_SPEED;
    private ArrayList<Ball> activeBalls = new ArrayList<>();
    private ArrayList<Item> itemList = new ArrayList<>();
    private static final int MAX_BALLS = 10;
    private Boss boss;
    private int boss_hp = 100;
    private long previousTime = 0;
    private double accumulator = 0.0;
    private static final double POWERUP_DROP_RATE = 1;
    private double actualPaddleWidth = 70.0;
    private double actualPaddleHeight = 14.0;
    private double paddleScale = 1.45;
    private boolean shootingActive = false;
    private long lastShotTime = 0;
    private ArrayList<Bullet> bullets = new ArrayList<>();
    private static final long SHOOT_INTERVAL_MS = 500; // 0.5 giây
    private long shootingEndTime = 0;
    private boolean isPaddleExpanded = false;
    private boolean isPaddleShrunk = false;
    private boolean isSpeedBuffActive = false;
    private long speedBuffStartTime = 0;
    private final long SPEED_BUFF_DURATION = 8000; // 8 giây
    private double originalBallSpeed = 0;
    private long expandEndTime = 0;
    private long shrinkEndTime = 0;
    private double targetPaddleScale = 1.0;      // kích thước mục tiêu
    private long paddleTransformStart = 0;       // thời gian bắt đầu phóng to/thu nhỏ
    private final long PADDLE_TRANSFORM_DURATION = 2000; // 2 giây
    private boolean paddleBlinking = false;      // bật nháy sáng
    private long blinkStartTime = 0;
    private final long BLINK_DURATION = 2000;    // nháy sáng 2 giây
    // Âm thanh hiệu ứng
    private javafx.scene.media.MediaPlayer bruhSound;
    private javafx.scene.media.MediaPlayer clickSound;
    private javafx.scene.media.Media gunLoadMedia;
    private javafx.scene.media.Media gunShotMedia;
    private javafx.scene.media.Media brickHitMedia;
    private BackgroundMusic backgroundMusic;
    private BackgroundMusic inGameMusic;
    private javafx.scene.media.AudioClip powerupSound;
    private javafx.scene.media.MediaPlayer gameOverMusic;
    private javafx.scene.media.AudioClip bombSound;
    private Media bombMedia;


    private double getScaledPaddleX() {
        return paddleX + (actualPaddleWidth - getScaledPaddleWidth()) / 2;
    }

    private double getScaledPaddleY() {
        return paddleY + (actualPaddleHeight - getScaledPaddleHeight()) / 2;
    }

    @FXML
    private void pauseGame() {
        if (gameLoop != null && !isPaused) {
            playClickSound();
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
            playClickSound();
            isPaused = false;
            pauseMenu.setVisible(false);
            gameCanvas.setEffect(null);

            javafx.animation.PauseTransition delay = new javafx.animation.PauseTransition(javafx.util.Duration.millis(100));
            delay.setOnFinished(e -> gameLoop.start());
            delay.play();
        }
    }


    @FXML
    private void backToMainMenu() {
        playClickSound();
        pauseMenu.setVisible(false);
        playingScene.setVisible(false);
        menuScene.setVisible(true);
        isPaused = false;
        if (gameLoop != null) gameLoop.stop();
        gameCanvas.setEffect(null);
        if (inGameMusic != null) inGameMusic.stop();
        if (backgroundMusic != null) backgroundMusic.play();
    }
    @FXML
    private void saveGameAction() {
        GameState state = new GameState();
        state.score = this.score;
        state.round = this.round;
        state.paddleX = this.paddleX;
        state.paddleScale = this.paddleScale;
        state.health = this.lives;
        state.ballReleased = this.ballReleased;

        // 🟣 Ghi lại vị trí và vận tốc bóng
        if (!activeBalls.isEmpty()) {
            Ball mainBall = activeBalls.get(0);
            state.ballX = mainBall.x;
            state.ballY = mainBall.y;
            state.ballXSpeed = mainBall.xSpeed;
            state.ballYSpeed = mainBall.ySpeed;
        }

        for (Wall w : brickList) {
            state.walls.add(new GameState.WallData(w.x, w.y, w.wallType, w.health));
        }

        SaveManager.saveGame(state);
    }


    @FXML
    private void loadGameAction() {
        playClickSound();

        // 🧠 Dừng nhạc trước khi mở hộp thoại load
        try {
            if (backgroundMusic != null) backgroundMusic.setVolume(1.0);
            if (inGameMusic != null) inGameMusic.stop();
            if (gameOverMusic != null) gameOverMusic.stop();
        } catch (Exception ignored) {}

        // 📁 Lấy danh sách file save
        List<File> saves = SaveManager.listSaves();
        if (saves.isEmpty()) {
            System.out.println("⚠ Không có file save nào!");
            return;
        }

        javafx.stage.Stage stage = new javafx.stage.Stage();
        javafx.scene.control.ListView<String> listView = new javafx.scene.control.ListView<>();
        javafx.collections.ObservableList<String> items = javafx.collections.FXCollections.observableArrayList();

        for (File file : saves) {
            long modified = file.lastModified();
            String date = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(modified);
            items.add(file.getName() + " | " + date);
        }
        listView.setItems(items);

        javafx.scene.control.Button loadBtn = new javafx.scene.control.Button("Load");
        javafx.scene.control.Button deleteBtn = new javafx.scene.control.Button("🗑 Delete");
        javafx.scene.control.Button closeBtn = new javafx.scene.control.Button("Close");

        // 🟢 Load game khi chọn
        loadBtn.setOnAction(e -> {
            int index = listView.getSelectionModel().getSelectedIndex();
            if (index >= 0) {
                GameState state = SaveManager.loadGame(saves.get(index));
                if (state != null) {
                    // 🚀 Dùng Thread phụ để tránh freeze khi load
                    new Thread(() -> {
                        try {
                            Thread.sleep(100); // tránh chặn FX thread
                        } catch (InterruptedException ignored) {}
                        javafx.application.Platform.runLater(() -> {
                            restoreGameState(state);
                            stage.close();
                        });
                    }).start();
                }
            }
        });

        // 🗑 Xóa file
        deleteBtn.setOnAction(e -> {
            int index = listView.getSelectionModel().getSelectedIndex();
            if (index >= 0) {
                File selectedFile = saves.get(index);
                javafx.scene.control.Alert confirm = new javafx.scene.control.Alert(
                        javafx.scene.control.Alert.AlertType.CONFIRMATION,
                        "Bạn có chắc muốn xóa bản ghi '" + selectedFile.getName() + "' không?",
                        javafx.scene.control.ButtonType.YES, javafx.scene.control.ButtonType.NO
                );
                confirm.setTitle("Xác nhận xoá");
                confirm.showAndWait().ifPresent(response -> {
                    if (response == javafx.scene.control.ButtonType.YES) {
                        System.gc();
                        boolean deleted = selectedFile.delete();
                        if (deleted) {
                            System.out.println("✅ Đã xoá: " + selectedFile.getName());
                            saves.remove(index);
                            items.remove(index);
                        } else {
                            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                                    javafx.scene.control.Alert.AlertType.ERROR,
                                    "⚠ Không thể xoá file " + selectedFile.getName() + ".",
                                    javafx.scene.control.ButtonType.OK
                            );
                            alert.setTitle("Lỗi xoá file");
                            alert.show();
                        }
                    }
                });
            }
        });

        closeBtn.setOnAction(e -> stage.close());

        // 🪟 Layout
        javafx.scene.layout.HBox buttonBox = new javafx.scene.layout.HBox(10, loadBtn, deleteBtn, closeBtn);
        buttonBox.setStyle("-fx-alignment: center;");

        javafx.scene.layout.VBox vbox = new javafx.scene.layout.VBox(10, listView, buttonBox);
        vbox.setStyle("-fx-padding: 15; -fx-background-color: #2c3e50;");

        javafx.scene.Scene scene = new javafx.scene.Scene(vbox, 380, 320);
        stage.setScene(scene);
        stage.setTitle("📂 Chọn bản ghi để Load / Delete");
        stage.show();
    }


    private void restoreGameState(GameState state) {
        resetAllBuffs();

        // 🚫 1. Tạm dừng vòng lặp game nếu đang chạy
        if (gameLoop != null) gameLoop.stop();

        // 🧹 2. Xóa sạch dữ liệu hiện tại
        activeBalls.clear();
        brickList.clear();
        itemList.clear();
        explosionEffects.clear();

        // 💾 3. Phục hồi thông tin cơ bản
        this.score = state.score;
        this.round = state.round;
        this.paddleX = state.paddleX;
        this.paddleScale = state.paddleScale;
        this.lives = state.health;

        // ⚙️ Buff Paddle
        this.isPaddleExpanded = state.isPaddleExpanded;
        this.expandEndTime = state.expandEndTime;
        long now = System.currentTimeMillis();

        if (state.isPaddleExpanded) {
            // Nếu thời gian cũ không hợp lệ hoặc đã qua → buff đã hết
            if (state.expandEndTime == 0 || now > state.expandEndTime) {
                isPaddleExpanded = false;
                expandEndTime = 0;
                startPaddleTransform(1.45); // thu về
            } else {
                // Buff còn hiệu lực → giữ nguyên và tính lại thời gian còn lại
                long remaining = state.expandEndTime - now;
                expandEndTime = now + remaining;
                isPaddleExpanded = true;
                startPaddleTransform(1.7); // hiển thị đúng kích thước buff
            }
        } else {
            isPaddleExpanded = false;
            expandEndTime = 0;
        }

        this.scoreLabel.setText("Score: " + score);
        this.livesLabel.setText("Shields: " + lives);

        // 🧱 4. Tạo lại gạch
        for (GameState.WallData w : state.walls) {
            Wall wall = new Wall(w.x, w.y, w.wallType, state.round);
            wall.health = w.health;
            if (wall.health <= 0) {
                wall.isRemoved = true;
                wall.isExploding = false;
            }
            brickList.add(wall);
        }
        updateBrickGrid();

        // 🔵 5. Bóng
        double ballX = state.ballX;
        double ballY = state.ballY;
        if (ballY < 120) ballY = 620;

        Ball ball = new Ball(ballX, ballY, state.ballXSpeed, state.ballYSpeed);
        activeBalls.add(ball);

        if (!state.ballReleased || (Math.abs(state.ballXSpeed) < 0.001 && Math.abs(state.ballYSpeed) < 0.001)) {
            ballReleased = false;
            ball.xSpeed = 0;
            ball.ySpeed = 0;
            ball.x = paddleX + getScaledPaddleWidth() / 2.0;
            ball.y = paddleY - 5.0;
        } else {
            ballReleased = true;
        }

        // 🟦 6. Paddle
        paddle.setLayoutX(state.paddleX);
        paddleScale = state.paddleScale;

        // 🖥 7. Hiển thị scene
        menuScene.setVisible(false);
        helpScene.setVisible(false);
        scoresScene.setVisible(false);
        gameOverScene.setVisible(false);
        playingScene.setVisible(true);
        playingScene.requestFocus();

        // 🎵 8. Nhạc
        if (backgroundMusic != null) backgroundMusic.stop();
        javafx.application.Platform.runLater(() -> {
            try {
                if (isMusicOn && inGameMusic != null) {
                    inGameMusic.stop();
                    inGameMusic.play();
                }
            } catch (Exception e) {
                System.out.println("⚠ Lỗi phát nhạc sau load: " + e.getMessage());
            }

            // 🧩 9. Vẽ lại frame
            render();
            gameOver = false;
            isPaused = false;
            gameRunning = true;

            // ✅ 10. Countdown rồi khởi động lại game
            Label countdownLabel = new Label("3");
            countdownLabel.setTextFill(Color.WHITE);
            countdownLabel.setFont(javafx.scene.text.Font.font("Arial Black", 64));
            countdownLabel.setLayoutX(230);
            countdownLabel.setLayoutY(300);
            countdownLabel.setOpacity(0);
            playingScene.getChildren().add(countdownLabel);

            javafx.animation.FadeTransition fadeIn = new javafx.animation.FadeTransition(javafx.util.Duration.millis(300), countdownLabel);
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);

            javafx.animation.Timeline countdown = new javafx.animation.Timeline(
                    new javafx.animation.KeyFrame(javafx.util.Duration.seconds(0), e -> countdownLabel.setText("3")),
                    new javafx.animation.KeyFrame(javafx.util.Duration.seconds(1), e -> countdownLabel.setText("2")),
                    new javafx.animation.KeyFrame(javafx.util.Duration.seconds(2), e -> countdownLabel.setText("1")),
                    new javafx.animation.KeyFrame(javafx.util.Duration.seconds(3), e -> countdownLabel.setText("GO!")),
                    new javafx.animation.KeyFrame(javafx.util.Duration.seconds(3.4),
                            e -> playingScene.getChildren().remove(countdownLabel))
            );

            countdown.setOnFinished(e -> {
                if (isMusicOn && inGameMusic != null) {
                    try {
                        inGameMusic.stop();
                        inGameMusic.play();
                    } catch (Exception ex) {
                        System.out.println("⚠ Lỗi phát nhạc in-game sau load: " + ex.getMessage());
                    }
                }
                startGameLoop();
            });

            fadeIn.play();
            countdown.play();
        });

        System.out.println("canvas: " + gameCanvas);
        System.out.println("gc: " + gc);
        System.out.println("scene: " + (gameCanvas != null ? gameCanvas.getScene() : null));
    }



    private void playClickSound() {
        try {
            javafx.scene.media.Media clickMedia = new javafx.scene.media.Media(
                    Objects.requireNonNull(getClass().getResource("/com/example/arkanoid1/Sound/clickSound.mp3")).toExternalForm()
            );
            javafx.scene.media.MediaPlayer player = new javafx.scene.media.MediaPlayer(clickMedia);
            player.setVolume(GlobalVolume.SFX); // nhẹ hơn 1 chút nghe tự nhiên hơn
            player.play();
        } catch (Exception e) {
            System.out.println("⚠ Không thể phát click.mp3");
        }
    }

    private void loseHealth(int amount) {
        // 🎵 Âm thanh khi mất máu
        if (bruhSound != null) {
            bruhSound.stop();
            bruhSound.play();
        }

        lives = Math.max(0, lives - amount);
        livesLabel.setText("Shields: " + lives);

        // Hiệu ứng flash đỏ nhẹ
        gc.setGlobalAlpha(0.3);
        gc.setFill(Color.RED);
        gc.fillRect(0, 0, SCENE_WIDTH, SCENE_HEIGHT);
        gc.setGlobalAlpha(1.0);

        // 🧠 Nếu hết máu thì end game
        if (lives <= 0 && !gameOver) {
            gameOver = true;
            playingScene.setVisible(false);
            gameOverScene.setVisible(true);
            gameOverTitleLabel.setText("GAME OVER");
            gameOverScoreLabel.setText("Your Score: " + score);

            currentScore = score;
            currentRound = round;
            if (gameLoop != null) gameLoop.stop();

            if (gameOverRestartButton != null)
                gameOverRestartButton.setDisable(false);
            if (gameOverMenuButton != null)
                gameOverMenuButton.setDisable(false);
            if (inGameMusic != null) inGameMusic.stop();
            if (gameOverMusic != null) gameOverMusic.seek(Duration.ZERO);
            if (gameOverMusic != null) gameOverMusic.play();
            checkHighScore();
        }
    }


    private void showThunderEffect(Runnable afterEffect) {
        try {
            thunderEffect.setImage(new Image(getClass().getResource(
                    "/com/example/arkanoid1/images/thunder.gif").toExternalForm()));
        } catch (Exception e) {
            System.out.println("Không tìm thấy thunder.gif");
            if (afterEffect != null) afterEffect.run();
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

    @FXML
    public void initialize() {
        this.gc = this.gameCanvas.getGraphicsContext2D();

        double scaledWidth = getScaledPaddleWidth();
        this.paddleX = (520.0 - scaledWidth) / 2.0;
        this.paddleY = 650.0;

        this.paddle.setVisible(false);

        resetBallsToPaddle();
        this.paddle.setManaged(false);

        this.ship = new Ship(this.paddleX + scaledWidth / 2, this.paddleY, "small", 5);

        this.paddle.setVisible(false);
        this.paddle.setOpacity(0.0);
        this.playingScene.setOnMouseMoved(this::movePaddleMouse);
        this.playingScene.setOnMouseClicked(this::releaseBall);
        this.playingScene.setOnMouseDragged(this::movePaddleMouse);
        this.playingScene.setFocusTraversable(false);
        this.livesLabel.setText("Shields: " + this.lives);
        this.scoreLabel.setText("Score: " + this.score);
        if (this.gameOverRestartButton != null) {
            this.gameOverRestartButton.setDisable(true);
        }
        if (this.gameOverMenuButton != null) {
            this.gameOverMenuButton.setDisable(true);
        }

        this.gameOverScene.setVisible(false);
        this.loadScores();
        this.initializeStarParticles();
        resetBallsToPaddle();
        try {
            Image bgImage = new Image(Objects.requireNonNull(
                    getClass().getResource("/com/example/arkanoid1/images/menuBackground.gif")).toExternalForm()
            );
            ImageView bgView = new ImageView(bgImage);
            bgView.fitWidthProperty().bind(menuScene.widthProperty());
            bgView.fitHeightProperty().bind(menuScene.heightProperty());
            bgView.setPreserveRatio(false);
            bgView.setOpacity(0.9);
            menuScene.getChildren().add(0, bgView);
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải background: " + e.getMessage());
        }
        try {
            Image pauseImg = new Image(getClass().getResource("/com/example/arkanoid1/images/pause.png").toExternalForm());
            pauseIcon.setImage(pauseImg);
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải ảnh pause: " + e.getMessage());
        }
        playingScene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case P:
                case ESCAPE:
                    if (isPaused) {
                        resumeGame();
                    } else {
                        pauseGame();
                    }
                    break;
            }
        });
        try {
            Image bgImage = new Image(Objects.requireNonNull(
                    getClass().getResource("/com/example/arkanoid1/images/menuBackground.gif")).toExternalForm()
            );
            ImageView bgView = new ImageView(bgImage);
            bgView.fitWidthProperty().bind(helpScene.widthProperty());
            bgView.fitHeightProperty().bind(helpScene.heightProperty());
            bgView.setPreserveRatio(false);
            bgView.setOpacity(0.9);
            helpScene.getChildren().add(0, bgView);
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải background: " + e.getMessage());
        }
        try {
            Image bgImage = new Image(Objects.requireNonNull(
                    getClass().getResource("/com/example/arkanoid1/images/menuBackground.gif")).toExternalForm()
            );
            ImageView bgView = new ImageView(bgImage);
            bgView.fitWidthProperty().bind(scoresScene.widthProperty());
            bgView.fitHeightProperty().bind(scoresScene.heightProperty());
            bgView.setPreserveRatio(false);
            bgView.setOpacity(0.9);
            scoresScene.getChildren().add(0, bgView);
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải background: " + e.getMessage());
        }
        try {
            backgroundMusic = new BackgroundMusic("/com/example/arkanoid1/Sound/menuMusic.mp3");
            backgroundMusic.setVolume(0.6);
            inGameMusic = new BackgroundMusic("/com/example/arkanoid1/Sound/inGameMusic.mp3");
        } catch (Exception e) {
            System.out.println("⚠ Lỗi khởi tạo nhạc: " + e.getMessage());
        }

        if (backgroundMusic != null) {
            new Thread(() -> {
                try {
                    Thread.sleep(500); // đợi nửa giây cho UI sẵn sàng
                } catch (InterruptedException ignored) {}
                javafx.application.Platform.runLater(() -> {
                    if (isMusicOn) {
                        try {
                            backgroundMusic.play();
                        } catch (Exception e) {
                            System.out.println("⚠ Lỗi phát nhạc nền: " + e.getMessage());
                        }
                    }
                });
            }).start();
        }
        try {
            javafx.scene.media.Media bruhMedia = new javafx.scene.media.Media(
                    Objects.requireNonNull(getClass().getResource("/com/example/arkanoid1/Sound/lostShield.mp3")).toExternalForm()
            );
            bruhSound = new javafx.scene.media.MediaPlayer(bruhMedia);
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải âm thanh lostShield.mp3");
        }
        try {
            javafx.scene.media.Media clickMedia = new javafx.scene.media.Media(
                    Objects.requireNonNull(getClass().getResource("/com/example/arkanoid1/Sound/clickSound.mp3")).toExternalForm()
            );
            clickSound = new javafx.scene.media.MediaPlayer(clickMedia);
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải âm thanh click.mp3");
        }
        try {
            gunLoadMedia = new javafx.scene.media.Media(
                    Objects.requireNonNull(getClass().getResource("/com/example/arkanoid1/Sound/gunLoad.mp3")).toExternalForm()
            );
            gunShotMedia = new javafx.scene.media.Media(
                    Objects.requireNonNull(getClass().getResource("/com/example/arkanoid1/Sound/gun-shot.mp3")).toExternalForm()
            );
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải gunLoad.mp3 hoặc gun-shot.mp3");
        }
        try {
            bombMedia = new Media(
                    Objects.requireNonNull(
                            getClass().getResource("/com/example/arkanoid1/Sound/bomb.mp3")
                    ).toExternalForm()
            );
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải bomb.mp3");
        }

        try {
            brickHitMedia = new javafx.scene.media.Media(
                    Objects.requireNonNull(getClass().getResource("/com/example/arkanoid1/Sound/brickHit.mp3")).toExternalForm()
            );
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải brickHit.mp3");
        }
        try {
            Media media = new Media(
                    Objects.requireNonNull(
                            getClass().getResource("/com/example/arkanoid1/Sound/gameOver.mp3")
                    ).toExternalForm()
            );
            gameOverMusic = new MediaPlayer(media);
            gameOverMusic.setVolume(GlobalVolume.SFX);
            gameOverMusic.setCycleCount(1);
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải gameOver.mp3: " + e.getMessage());
        }
        try {
            powerupSound = new AudioClip(
                    Objects.requireNonNull(
                            getClass().getResource("/com/example/arkanoid1/Sound/powerup.mp3")
                    ).toExternalForm()
            );
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải powerup.mp3");
        }
        try {
            bombSound = new AudioClip(
                    Objects.requireNonNull(
                            getClass().getResource("/com/example/arkanoid1/Sound/Bomb.mp3")
                    ).toExternalForm()
            );
            bombSound.setVolume(GlobalVolume.SFX); // âm lượng theo slider hiệu ứng
        } catch (Exception e) {
            System.out.println("⚠ Không thể tải Bomb.mp3");
        }


        setupStyles();
        this.helpScene.setVisible(false);
        this.scoresScene.setVisible(false);
        this.playingScene.setVisible(false);
        this.gameOverScene.setVisible(false);
        this.pauseMenu.setVisible(false);
        if (musicToggleButton != null) {
            musicToggleButton.setOnAction(e -> toggleMusic());
        }

        if (volumeSlider != null) {
            volumeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
                double vol = newVal.doubleValue();
                if (backgroundMusic != null) backgroundMusic.setVolume(vol);
                if (inGameMusic != null) inGameMusic.setVolume(vol);
                if (gameOverMusic != null) gameOverMusic.setVolume(vol);
            });
        }
        if (sfxSlider != null) {
            sfxSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
                double sfxVol = newVal.doubleValue();

                // Gán lại volume cho tất cả MediaPlayer thực sự đang được dùng
                if (clickSound != null) clickSound.setVolume(sfxVol);
                if (bruhSound != null) bruhSound.setVolume(sfxVol);
                if (gameOverMusic != null) gameOverMusic.setVolume(sfxVol);
                if (powerupSound != null) powerupSound.setVolume(sfxVol);

                // Cập nhật giá trị volume chung để dùng cho player mới
                GlobalVolume.SFX = sfxVol;
            });
        }



        this.menuScene.setVisible(true);

    }

    private void setupGameOverScene() {
        gameOverTitleLabel.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 36px; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, rgba(255,215,0,0.8), 10, 0.5, 0, 0);");
        gameOverScoreLabel.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 24px; -fx-font-weight: bold;");

        gameOverRestartButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        gameOverMenuButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
    }

    @FXML
    private void gameOverRestartAction() {
        if (inGameMusic != null) {
            inGameMusic.play();
        }
        this.startGame();
        isGameStarting = true;
        showThunderEffect(() -> {
            isGameStarting = false;
        });
    }

    @FXML
    private void gameOverMenuAction() {
        this.showMenu();
        if (inGameMusic != null) inGameMusic.stop();
        if (backgroundMusic != null) backgroundMusic.play();
    }
    private Ball createNewBall(double x, double y, double xSpeed, double ySpeed) {
        return new Ball(x, y, xSpeed, ySpeed);
    }

    private void createMultiBalls(Ball originalBall) {
        if (activeBalls.size() >= MAX_BALLS) return;
        if (!ballReleased) return;

        double originalSpeed = Math.sqrt(originalBall.xSpeed * originalBall.xSpeed +
                originalBall.ySpeed * originalBall.ySpeed);

        int ballsToCreate = Math.min(2, MAX_BALLS - activeBalls.size());

        for (int i = 0; i < ballsToCreate; i++) {
            double angleVariation = Math.toRadians(30 * (i + 1));
            double newAngle = Math.atan2(originalBall.ySpeed, originalBall.xSpeed) +
                    (i == 0 ? angleVariation : -angleVariation);

            double newXSpeed = originalSpeed * Math.cos(newAngle);
            double newYSpeed = originalSpeed * Math.sin(newAngle);

            Ball newBall = createNewBall(originalBall.x, originalBall.y, newXSpeed, newYSpeed);
            activeBalls.add(newBall);
        }
    }

    private void activateShootingBuff() {
        // 🔊 Phát âm thanh load đạn
        if (shootingActive) {
            shootingEndTime = System.currentTimeMillis() + 8000;
            showBuffText("🔫 SHOOTING EXTENDED!");
            return;
        }

        // 🔊 Phát âm thanh load đạn
        if (gunLoadMedia != null) {
            try {
                javafx.scene.media.MediaPlayer loadSound = new javafx.scene.media.MediaPlayer(gunLoadMedia);
                loadSound.setVolume(GlobalVolume.SFX * 1.3);
                loadSound.setOnEndOfMedia(loadSound::dispose); // tự giải phóng khi phát xong
                loadSound.play();
            } catch (Exception ex) {
                System.out.println("⚠ Lỗi phát gun-load: " + ex.getMessage());
            }
        }

        // 🕒 Delay 2 giây rồi mới cho phép bắn
        javafx.animation.PauseTransition delay = new javafx.animation.PauseTransition(javafx.util.Duration.seconds(2));
        delay.setOnFinished(e -> {
            shootingActive = true;
            shootingEndTime = System.currentTimeMillis() + 8000; // hiệu lực 8 giây
            showBuffText("🔫 SHOOTING READY!");
        });
        delay.play();
    }


    private void activateX2PaddlePowerup() {
        if (!isPaddleExpanded) {
            isPaddleExpanded = true;
            isPaddleShrunk = false;
            startPaddleTransform(2.0); // kích hoạt hiệu ứng to dần
            expandEndTime = System.currentTimeMillis() + 8000; // hiệu lực 8s
        }
    }
    private void activateHalfPaddlePowerup() {
        if (!isPaddleShrunk) {
            isPaddleShrunk = true;
            isPaddleExpanded = false;
            startPaddleTransform(0.7); // kích hoạt hiệu ứng co dần
            shrinkEndTime = System.currentTimeMillis() + 8000; // hiệu lực 8s
        }
    }

    private void activateX2SpeedPointPowerup() {
        if (!isSpeedBuffActive) {
            originalBallSpeed = BALL_SPEED;
            BALL_SPEED *= 1.5;
            isSpeedBuffActive = true;
        }

        // ✅ Dù đang active hay không, reset thời gian buff
        speedBuffStartTime = System.currentTimeMillis();

        // ⚡ Cập nhật tốc độ thực tế cho tất cả bóng đang hoạt động
        for (Ball b : activeBalls) {
            double currentSpeed = Math.sqrt(b.xSpeed * b.xSpeed + b.ySpeed * b.ySpeed);
            double factor = BALL_SPEED / currentSpeed;
            b.xSpeed *= factor;
            b.ySpeed *= factor;
        }

        // 🎵 Hiệu ứng + điểm
        score += 200;
        scoreLabel.setText("Score: " + score);
        showBuffText("⚡ SPEED BOOST!");
    }


    private void activateMinusHealthPowerup() {
        loseHealth(0);
        lives = Math.max(0, lives - 1);
        livesLabel.setText("Shields: " + lives);

        // Hiệu ứng flash đỏ nhẹ
        gc.setGlobalAlpha(0.3);
        gc.setFill(Color.RED);
        gc.fillRect(0, 0, SCENE_WIDTH, SCENE_HEIGHT);
        gc.setGlobalAlpha(1.0);
    }

    private void activateMultiBallPowerup() {
        if (!ballReleased) return;

        ArrayList<Ball> ballsToProcess = new ArrayList<>(activeBalls);

        for (Ball ball : ballsToProcess) {
            createMultiBalls(ball);
        }
    }

    private void startPaddleTransform(double newScale) {
        targetPaddleScale = newScale;
        paddleTransformStart = System.currentTimeMillis();
        paddleBlinking = true;
        blinkStartTime = System.currentTimeMillis();
    }

    private void resetBallsToPaddle() {
        activeBalls.clear();
        double scaledWidth = getScaledPaddleWidth();
        double scaledHeight = getScaledPaddleHeight();

        Ball mainBall = createNewBall(
                this.paddleX + scaledWidth / 2.0,
                this.paddleY - 5.0,
                0.0, 0.0
        );
        activeBalls.add(mainBall);
        ballReleased = false;

    }
    private void tryDropPowerup(double x, double y) {
        if (Math.random() < POWERUP_DROP_RATE) {
            double roll = Math.random();
            String powerupType;
            if (roll < 0.25) powerupType = "health";         //
            else if (roll < 0.5) powerupType = "powerItem"; // 25% All
            else if (roll < 0.75) powerupType = "secretBox";  //
            else powerupType = "bombItem";                   //
            itemList.add(new Item(x, y, powerupType));
        }
    }

    @FXML
    private void playButtonAction() {
        playClickSound();
        this.startGame();
        isGameStarting = true;
        showThunderEffect(() -> {
            menuScene.setVisible(false);
            playingScene.setVisible(true);
            isGameStarting = false;
        });
        if (backgroundMusic != null) backgroundMusic.stop();
        if (inGameMusic != null) inGameMusic.play();
    }

    @FXML
    private void helpButtonAction() {
        playClickSound();
        this.showHelp();
    }

    @FXML
    private void scoresButtonAction() {
        playClickSound();
        this.showScores();
    }

    @FXML
    private void returnButton1Action() {
        playClickSound();
        this.showMenu();
    }

    @FXML
    private void returnButton2Action() {
        playClickSound();
        this.showMenu();
    }

    @FXML
    private void restartGame() {
        playClickSound();
        this.startGame();
    }

    @FXML
    private void quitGame() {
        playClickSound();
        System.exit(0);
    }

    private void initializeStarParticles() {
        this.starParticles.clear();

        for (int i = 0; i < 100; ++i) {
            this.starParticles.add(new StarParticle(520.0, 700.0));
        }
    }

    private void startGame() {
        resetAllBuffs();
        if (this.gameLoop != null) {
            this.gameLoop.stop();
        }

        this.gameRunning = true;
        this.gameOver = false;
        this.isGameStarting = true;
        this.score = 0;
        this.round = 1;
        this.lives = 3;
        this.scoreLabel.setText("Score: " + this.score);
        this.livesLabel.setText("Shields: " + this.lives);

        double scaledWidth = getScaledPaddleWidth();

        this.paddleX = (520.0 - scaledWidth) / 2.0;
        this.paddleY = 650.0;
        this.paddle.setLayoutX(this.paddleX);
        this.ship = new Ship(this.paddleX + scaledWidth / 2, this.paddleY, "small", 5);

        resetBallsToPaddle();
        this.brickList.clear();
        this.explosionEffects.clear();
        this.itemList.clear();
        this.generateWalls(this.round);
        this.menuScene.setVisible(false);
        this.helpScene.setVisible(false);
        this.scoresScene.setVisible(false);
        this.playingScene.setVisible(true);
        this.gameOverScene.setVisible(false);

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
    }

    private void showHelp() {
        this.menuScene.setVisible(false);
        this.helpScene.setVisible(true);
        this.scoresScene.setVisible(false);
        this.playingScene.setVisible(false);
        this.gameOverScene.setVisible(false);
    }

    private void showScores() {
        this.scoresVBox.getChildren().clear();
        scoresVBox.setSpacing(3);
        scoresVBox.setLayoutX(160.0);
        scoresVBox.setLayoutY(130.0);
        HBox headerBox = new HBox();
        headerBox.setSpacing(20);
        headerBox.setStyle("-fx-padding: 0 0 5 0;");
        headerBox.setPrefWidth(200);
        headerBox.setAlignment(javafx.geometry.Pos.CENTER);

        Label rankHeader = new Label("RANK");
        rankHeader.setStyle("-fx-text-fill: #3498db; -fx-font-size: 14px; -fx-font-weight: bold; -fx-min-width: 50; -fx-alignment: center;");

        Label scoreHeader = new Label("SCORE");
        scoreHeader.setStyle("-fx-text-fill: #3498db; -fx-font-size: 14px; -fx-font-weight: bold; -fx-min-width: 80; -fx-alignment: center;");

        Label dateHeader = new Label("DATE");
        dateHeader.setStyle("-fx-text-fill: #3498db; -fx-font-size: 14px; -fx-font-weight: bold; -fx-min-width: 70; -fx-alignment: center;");

        headerBox.getChildren().addAll(rankHeader, scoreHeader, dateHeader);
        scoresVBox.getChildren().add(headerBox);
        Rectangle separator = new Rectangle(200, 1);
        separator.setFill(Color.web("#3498db"));
        separator.setStyle("-fx-arc-width: 0; -fx-arc-height: 0;");
        scoresVBox.getChildren().add(separator);

        int rank = 1;
        boolean hasScores = false;

        for (Score s : this.scoreList) {
            if (rank > 10) break;

            hasScores = true;
            HBox scoreRow = new HBox();
            scoreRow.setSpacing(20);
            scoreRow.setStyle("-fx-padding: 4 0; -fx-alignment: center;");
            scoreRow.setPrefWidth(200);

            Label rankLabel = new Label(String.valueOf(rank));
            String rankColor;
            if (rank == 1) {
                rankColor = "#FFD700";
            } else if (rank == 2) {
                rankColor = "#C0C0C0";
            } else if (rank == 3) {
                rankColor = "#CD7F32";
            } else {
                rankColor = "#ECF0F1";
            }
            rankLabel.setStyle("-fx-text-fill: " + rankColor + "; -fx-font-size: 14px; -fx-font-weight: bold; -fx-min-width: 50; -fx-alignment: center;");

            Label scoreLabel = new Label(String.format("%,d", s.totalScore));
            scoreLabel.setStyle("-fx-text-fill: #2ECC71; -fx-font-size: 14px; -fx-font-weight: bold; -fx-min-width: 80; -fx-alignment: center;");

            Label dateLabel = new Label(s.getFormattedDate());
            dateLabel.setStyle("-fx-text-fill: #BDC3C7; -fx-font-size: 12px; -fx-min-width: 70; -fx-alignment: center;");

            scoreRow.getChildren().addAll(rankLabel, scoreLabel, dateLabel);
            scoresVBox.getChildren().add(scoreRow);
            rank++;
        }

        if (!hasScores) {
            Label noScoresLabel = new Label("No high scores yet!\nBe the first to set a record!");
            noScoresLabel.setStyle("-fx-text-fill: #7F8C8D; -fx-font-size: 14px; -fx-font-weight: bold; -fx-alignment: center; -fx-text-alignment: center;");
            noScoresLabel.setMaxWidth(200);
            noScoresLabel.setWrapText(true);
            scoresVBox.getChildren().add(noScoresLabel);
        }

        this.menuScene.setVisible(false);
        this.helpScene.setVisible(false);
        this.scoresScene.setVisible(true);
        this.playingScene.setVisible(false);
        this.gameOverScene.setVisible(false);
    }

    private void startGameLoop() {
        if (this.gameLoop != null) {
            this.gameLoop.stop();
        }

        this.gameLoop = new AnimationTimer() {
            public void handle(long now) {
                if (!HelloController.this.gameOver && !HelloController.this.isPaused) {
                    HelloController.this.update();
                    HelloController.this.render();
                }
            }
        };
        this.gameLoop.start();
    }


    private void generateWalls(int stage) {
        this.brickList.clear();
        double wallWidth = 44.0;
        double wallHeight = 20.0;
        double startX = 8.0;
        double startY = 50.0;

        if (stage == 1) {
            String[][] level1 ={
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"pink","blue","red","empty","yellow","green","blue","empty","orange","pink","blue"},
                    {"blue","empty","empty","empty","orange","empty","pink","empty","empty","empty","red"},
                    {"green","empty","empty","empty","red","empty","yellow","empty","empty","empty","orange"},
                    {"yellow","empty","empty","empty","red","empty","green","empty","empty","empty","blue"},
                    {"orange","empty","empty","empty","pink","blue","red","empty","empty","empty","pink"},
                    {"red","empty","empty","empty","green","empty","orange","yellow","empty","empty","red"},
                    {"blue","pink","yellow","empty","blue","empty","empty","red","green","empty","orange"}
            };

            this.createBricksFromPattern(level1, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 2) {
            String[][] level2 =  {
                    {"empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty","empty"},
                    {"red","orange","empty","blue","yellow","empty","green","empty","pink","red","red","empty"},
                    {"orange","empty","red","empty","blue","pink","blue","empty","red","empty","orange","empty"},
                    {"red","empty","pink","empty","green","empty","yellow","empty","orange","empty","red","empty"},
                    {"yellow","empty","empty","empty","blue","empty","pink","empty","green","empty","red","empty"},
                    {"orange","empty","empty","empty","green","empty","blue","empty","pink","empty","yellow","empty"},
                    {"pink","empty","empty","empty","yellow","empty","green","empty","orange","empty","red","empty"},
                    {"red","empty","empty","empty","blue","empty","orange","empty","pink","red","yellow","empty"}
            };
            this.createBricksFromPattern(level2, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 3) {
            String[][] level3 = {
                    {"empty","empty","empty","silver","silver","silver","silver","silver","silver","empty","empty","empty"},
                    {"empty","empty","silver","blue","blue","silver","silver","blue","blue","silver","empty","empty"},
                    {"empty","silver","blue","cyan","blue","blue","blue","blue","cyan","blue","silver","empty"},
                    {"silver","blue","blue","blue","silver","silver","silver","silver","blue","blue","blue","silver"},
                    {"gray","silver","silver","silver","silver","silver","silver","silver","silver","silver","silver","gray"},
                    {"empty","empty","green","green","green","green","green","green","green","green","empty","empty"},
                    {"empty","yellow","yellow","yellow","yellow","yellow","yellow","yellow","yellow","yellow","yellow","empty"},
                    {"empty","empty","empty","orange","orange","orange","orange","orange","orange","empty","empty","empty"}
            };
            this.createBricksFromPattern(level3, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 4) {
            String[][] level4 =  {
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"red", "empty", "orange", "empty", "pink", "blue", "yellow", "empty", "green", "cyan", "empty"},
                    {"pink", "orange", "blue", "empty", "red", "empty", "empty", "empty", "silver", "empty", "empty"},
                    {"yellow", "empty", "green", "empty", "orange", "empty", "empty", "empty", "pink", "empty", "empty"},
                    {"cyan", "empty", "red", "empty", "yellow", "empty", "empty", "empty", "blue", "empty", "empty"},
                    {"blue", "empty", "pink", "empty", "green", "cyan", "red", "empty", "orange", "yellow", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}
            };
            this.createBricksFromPattern(level4, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 5) {
            String[][] level5 = {
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "red", "empty", "orange", "empty", "yellow", "empty", "green", "empty", "blue", "empty"},
                    {"empty", "empty", "orange", "empty", "yellow", "empty", "green", "empty", "blue", "empty", "empty"},
                    {"empty", "pink", "empty", "silver", "empty", "black", "empty", "gray", "empty", "red", "empty"},
                    {"empty", "empty", "silver", "empty", "black", "empty", "gray", "empty", "red", "empty", "empty"},
                    {"empty", "orange", "empty", "yellow", "empty", "green", "empty", "blue", "empty", "pink", "empty"},
                    {"empty", "empty", "yellow", "empty", "green", "empty", "blue", "empty", "pink", "empty", "empty"},
                    {"empty", "red", "empty", "orange", "empty", "yellow", "empty", "green", "empty", "blue", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}
            };
            this.createBricksFromPattern(level5, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 6) {
            String[][] level6 = {
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "red", "red", "red", "empty", "empty", "empty", "black", "black", "black", "empty"},
                    {"empty", "red", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "black", "empty"},
                    {"empty", "red", "empty", "empty", "silver", "silver", "silver", "empty", "empty", "black", "empty"},
                    {"empty", "empty", "empty", "silver", "empty", "empty", "empty", "silver", "empty", "empty", "empty"},
                    {"empty", "pink", "empty", "empty", "silver", "silver", "silver", "empty", "empty", "orange", "empty"},
                    {"empty", "pink", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "orange", "empty"},
                    {"empty", "pink", "pink", "pink", "empty", "empty", "empty", "orange", "orange", "orange", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}
            };
            this.createBricksFromPattern(level6, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 7) {
            String[][] level7 ={
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "red", "empty", "red", "empty", "red", "empty", "red", "empty", "empty"},
                    {"empty", "empty", "red", "blue", "white", "green", "black", "red", "red", "empty", "empty"},
                    {"empty", "empty", "empty", "white", "orange", "orange", "white", "white", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "green", "green", "red", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "red", "black", "pink", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "yellow", "blue", "orange", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "white", "silver", "orange", "orange", "white", "empty", "empty", "empty"},
                    {"empty", "empty", "red", "red", "yellow", "blue", "green", "red", "white", "empty", "empty"},
                    {"empty", "red", "red", "yellow", "green", "pink", "black", "red", "white", "red", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"},
                    {"empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty", "empty"}
            };

            this.createBricksFromPattern(level7, startX, startY, wallWidth, wallHeight, stage);
        } else if (stage == 8) {
            boss = new Boss(180, 100, 150, 75, boss_hp, "/com/example/arkanoid1/images/boss.gif" // path GIF
            );

            if (!playingScene.getChildren().contains(boss.bossView)) {
                playingScene.getChildren().add(boss.bossView);
            }

            updateBrickGrid();
        }

        this.updateBrickGrid();
    }

    private void createBricksFromPattern(String[][] pattern, double startX, double startY, double wallWidth, double wallHeight, int stage) {
        for (int row = 0; row < pattern.length; ++row) {
            for (int col = 0; col < pattern[row].length; ++col) {
                if (!pattern[row][col].equals("empty")) {
                    this.brickList.add(new Wall(startX + (double) col * (wallWidth + 2.0), startY + (double) row * (wallHeight + 2.0), pattern[row][col], stage));
                }
            }
        }
    }

    private void updateBrickGrid() {
        this.brickGrid.getChildren().clear();
        Wall[][] gridMap = new Wall[13][11];
        int remaining = 0;

        for (Wall wall : this.brickList) {
            if (!wall.isRemoved) {
                int col = (int) Math.round((wall.x - 8.0) / 46.0);
                int row = (int) Math.round((wall.y - 50.0) / 22.0);
                if (col >= 0 && col < 11 && row >= 0 && row < 13) {
                    gridMap[row][col] = wall;
                }
                remaining++;
            }
        }

        if (boss != null && !boss.isRemoved) {
            remaining++;
        }

        for (int row = 0; row < 13; ++row) {
            for (int col = 0; col < 11; ++col) {
                Rectangle rect = new Rectangle(44.0, 20.0);
                rect.setFill(Color.TRANSPARENT);
                rect.setStroke(Color.TRANSPARENT);
                this.brickGrid.add(rect, col, row);
            }
        }
    }

    private void movePaddleMouse(MouseEvent event) {
        if (this.gameRunning && !this.gameOver && !this.isPaused && !this.isTransitioning && !this.isGameStarting) {
            double mouseX = event.getX();
            double scaledWidth = getScaledPaddleWidth();
            double scaledHeight = getScaledPaddleHeight();
            double newPaddleX = mouseX - scaledWidth / 2;

            if (newPaddleX < 0.0) {
                newPaddleX = 0;
            }
            if (newPaddleX > 520.0 - scaledWidth ) {
                newPaddleX = 520.0 - scaledWidth ;
            }

            this.paddleX = newPaddleX;

            if (!this.ballReleased) {
                for (Ball ball : activeBalls) {
                    ball.x = this.paddleX + scaledWidth / 2.0;
                    ball.y = this.paddleY - 5.0;
                    ball.prevX = ball.x;
                    ball.prevY = ball.y;
                }
            }
        }
    }

    private void releaseBall(MouseEvent event) {
        if (this.gameRunning && !this.gameOver && !this.ballReleased && !this.isPaused && !this.isTransitioning && !this.isGameStarting) {
            this.ballReleased = true;
            double angle = Math.toRadians(45.0);
            for (Ball ball : activeBalls) {
                ball.xSpeed = BALL_SPEED * Math.cos(angle);
                ball.ySpeed = -BALL_SPEED * Math.sin(angle);
            }
        }
    }

    private void update() {
        for (int i = itemList.size() - 1; i >= 0; i--) {
            Item item = itemList.get(i);
            item.update();

            double scaledWidth = getScaledPaddleWidth();
            double scaledHeight = getScaledPaddleHeight();
            double scaledX = getScaledPaddleX();
            double scaledY = getScaledPaddleY();

            if (item.intersects(scaledX - 5, scaledY - 5, scaledWidth + 10, scaledHeight + 10)) {
                if (!ballReleased) continue;
                switch (item.getEffect()) {
                    case "health" -> {
                        lives++;
                        livesLabel.setText("Shields: " + lives);
                        showBuffText("+1 SHIELD");
                    }
                    case "balls" -> activateMultiBallPowerup();
                    case "x2Paddle" -> activateX2PaddlePowerup();
                    case "halfPaddle" -> activateHalfPaddlePowerup();
                    case "x2SpeedPoint" -> activateX2SpeedPointPowerup();
                    case "minusHealth" -> activateMinusHealthPowerup();
                    case "shooting" ->{
                        activateShootingBuff();
                    }
                    case "bomb" -> {
                        // Đỡ được bomb => an toàn
                        showBuffText("💣 DEFUSED!");
                    }
                }
                if (!"bomb".equals(item.getEffect()) && powerupSound != null) {
                    powerupSound.play();
                }
                item.deactivate();
                itemList.remove(i);
            }
            else if (item.getY() > SCENE_HEIGHT) {
                // Nếu là bomb mà không đỡ được → nổ trừ máu
                if (Objects.equals(item.getEffect(), "bomb")) {
                    if (bombMedia != null) {
                        try {
                            MediaPlayer bombSound = new MediaPlayer(bombMedia);
                            bombSound.setVolume(Math.min(GlobalVolume.SFX * 1.3, 1.0));
                            bombSound.setOnEndOfMedia(bombSound::dispose);
                            bombSound.play();
                        } catch (Exception ex) {
                            System.out.println("⚠ Lỗi phát bomb.mp3: " + ex.getMessage());
                        }
                    }

                    loseHealth(1);
                    lives = Math.max(0, lives - 1);
                    livesLabel.setText("Shields: " + lives);
                    showBuffText("💥 BOMB HIT!");
                    lastDamageTime = System.currentTimeMillis();
                    if (bombSound != null) bombSound.play();

                    // Hiệu ứng flash đỏ nhẹ
                    gc.setGlobalAlpha(0.3);
                    gc.setFill(Color.RED);
                    gc.fillRect(0, 0, SCENE_WIDTH, SCENE_HEIGHT);
                    gc.setGlobalAlpha(1.0);
                }

                itemList.remove(i);
            }



            else if (item.getY() > SCENE_HEIGHT) {
                itemList.remove(i);
            }
        }

        for (int i = activeBalls.size() - 1; i >= 0; i--) {
            Ball ball = activeBalls.get(i);

            if (!ballReleased) {
                double scaledWidth = getScaledPaddleWidth();
                ball.x = paddleX + scaledWidth / 2.0;
                ball.y = paddleY - 5.0;
                ball.prevX = ball.x;
                ball.prevY = ball.y;
            } else {
                ball.update();
                ball.checkCollisionWithBoundaries(0.0, 520.0, 0.0, 700.0);
                if (boss != null) {
                    ball.checkCollisionWithBoss(boss);
                }
                handleBallCollisions(ball);

                if (ball.isRemoved) {
                    activeBalls.remove(i);
                    handleBallLost();
                }
            }
        }
        // 🔫 BẮT ĐẦU: Shooting Logic (đặt ngay sau cập nhật bóng)
        if (shootingActive) {
            long now = System.currentTimeMillis();

            // Bắn 2 viên mỗi 0.5 giây
            if (now - lastShotTime > SHOOT_INTERVAL_MS) {
                double scaledWidth = getScaledPaddleWidth();
                double gunY = paddleY - 10;

                double leftGunX = paddleX - 4;
                double rightGunX = paddleX + scaledWidth - 2;

                bullets.add(new Bullet(leftGunX, gunY));
                bullets.add(new Bullet(rightGunX, gunY));
                if (gunShotMedia != null) {
                    javafx.scene.media.MediaPlayer shot = new javafx.scene.media.MediaPlayer(gunShotMedia);
                    shot.setVolume(GlobalVolume.SFX);
                    shot.play();
                }
                lastShotTime = now;
            }

            // Hết thời gian buff thì tắt
            if (now > shootingEndTime) {
                shootingActive = false;
            }
        }

// Cập nhật và xử lý va chạm đạn
        for (int i = bullets.size() - 1; i >= 0; i--) {
            Bullet bullet = bullets.get(i);
            bullet.update();

            for (Wall wall : brickList) {
                if (!wall.isRemoved && bullet.intersects(wall)) {
                    wall.takeDamage();
                    bullet.active = false;
                    score += 30;
                    scoreLabel.setText("Score: " + score);
                    break;
                }
            }

            if (!bullet.active) bullets.remove(i);
        }

        for (int i = this.explosionEffects.size() - 1; i >= 0; --i) {
            ExplosionEffect explosion = this.explosionEffects.get(i);
            explosion.update();
            if (explosion.isFinished()) {
                this.explosionEffects.remove(i);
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


        if (boss != null && !boss.isRemoved) {
            allDestroyed = false;
        }

        for (Wall w : this.brickList) {
            if (!w.isRemoved) {
                allDestroyed = false;
                break;
            }
        }

        if (boss != null && !boss.isRemoved) {
            allDestroyed = false;
        }


        if (allDestroyed && !isTransitioning) {
            isTransitioning = true;
            ++this.round;
            if (levelLabel != null) {
                levelLabel.setText("LEVEL: " + this.round);
            }
            if (this.round <= 8) {
                if (this.round == 2) {
                    isGameStarting = true;
                }
                resetBallsToPaddle();
                this.itemList.clear();
                this.explosionEffects.clear();
                this.generateWalls(this.round);

                showThunderEffect(() -> {
                    isTransitioning = false;
                    if (this.round == 2) {
                        isGameStarting = false;
                    }
                });
            } else {
                this.gameOver = true;
                this.playingScene.setVisible(false);
                this.gameOverScene.setVisible(true);
                gameOverTitleLabel.setText("CONGRATULATIONS!");
                gameOverScoreLabel.setText("Mission Complete! Final Score: " + this.score);

                this.currentScore = this.score;
                this.currentRound = this.round;
                this.gameLoop.stop();

                if (this.gameOverRestartButton != null)
                    this.gameOverRestartButton.setDisable(false);
                if (this.gameOverMenuButton != null)
                    this.gameOverMenuButton.setDisable(false);
                this.checkHighScore();
            }
        }

        if (isSpeedBuffActive && System.currentTimeMillis() - speedBuffStartTime > SPEED_BUFF_DURATION) {
            BALL_SPEED = originalBallSpeed;
            isSpeedBuffActive = false;
        }
// 🕒 HẾT HẠN BUFF PADDLE
        long now = System.currentTimeMillis();
        if (paddleTransformStart > 0) {
            long elapsed = System.currentTimeMillis() - paddleTransformStart;
            double progress = Math.min(1.0, (double) elapsed / PADDLE_TRANSFORM_DURATION);

            // ✅ Giữ tâm paddle trước khi scale
            double centerX = paddleX + getScaledPaddleWidth() / 2.0;

            // Lerp scale dần dần
            paddleScale += (targetPaddleScale - paddleScale) * 0.1;

            // ✅ Cập nhật lại paddleX theo tâm cũ
            paddleX = centerX - getScaledPaddleWidth() / 2.0;
            paddleX = Math.max(0, Math.min(paddleX, SCENE_WIDTH - getScaledPaddleWidth()));

            if (elapsed >= PADDLE_TRANSFORM_DURATION) {
                paddleScale = targetPaddleScale;
                paddleTransformStart = 0;
                paddleBlinking = false;
            }
        }
        if (isPaddleExpanded && now > expandEndTime) {
            isPaddleExpanded = false;
            startPaddleTransform(1.45); // thu nhỏ lại mượt về kích thước gốc
        }

        if (isPaddleShrunk && now > shrinkEndTime) {
            isPaddleShrunk = false;
            startPaddleTransform(1.45); // phóng to lại mượt về kích thước gốc
        }

// 🕒 HẾT HẠN SHOOTING
        if (shootingActive && now > shootingEndTime) {
            shootingActive = false;
        }

    }
    private void setupStyles() {
        scoresScene.setStyle("-fx-background-color: linear-gradient(to bottom, #1a1a2e, #16213e);");
        menuScene.setStyle("-fx-background-color: linear-gradient(to bottom, #2c3e50, #34495e);");
        helpScene.setStyle("-fx-background-color: linear-gradient(to bottom, #2c3e50, #34495e);");
        scoresScene.setStyle("-fx-background-color: linear-gradient(to bottom, #2c3e50, #34495e);");
        settingsButton.setStyle("-fx-background-color: #FF6B3D → #FF4500; -fx-text-fill: black; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        loadButton.setStyle("-fx-background-color: #FF6347; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        saveButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        playingScene.setStyle("-fx-background-color: #1a1a2e;");
        gameOverScene.setStyle("-fx-background-color: linear-gradient(to bottom, #2c3e50, #34495e);");
        scoreLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #ffeb3b;");
        livesLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #ff6b6b;");

        playingScene.lookupAll(".label").forEach(node -> {
            Label label = (Label) node;
            if (label.getText() != null && label.getText().contains("LEVEL")) {
                label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #3498db;");
            }
        });
        helpScene.lookupAll(".label").forEach(node -> {
            Label label = (Label) node;
            if (label.getText() != null) {
                if (label.getText().equals("HOW TO PLAY")) {
                    label.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");
                } else if (label.getText().contains("CONTROLS")) {
                    label.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #3498db;");
                } else if (label.getText().contains("OBJECTIVE")) {
                    label.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #e74c3c;");
                } else if (label.getText().contains("TIPS")) {
                    label.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #f39c12;");
                } else if (label.getText().startsWith("•")) {
                    label.setStyle("-fx-font-size: 16px; -fx-text-fill: #ecf0f1;");
                }
            }
        });
        scoresScene.lookupAll(".label").forEach(node -> {
            Label label = (Label) node;
            if (label.getText() != null && label.getText().equals("HIGH SCORES")) {
                label.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");
            }
        });
        scoresVBox.getChildren().forEach(node -> {
            if (node instanceof Label) {
                Label label = (Label) node;
                label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;");
            }
        });
        gameOverTitleLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #e74c3c;");
        gameOverScoreLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #ffeb3b;");
        playButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        helpButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        scoresButton.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");

        returnButton1.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 20;");
        returnButton2.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 20;");
        gameOverRestartButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 20;");
        gameOverMenuButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 20;");
        resumeButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        if (mainMenuButton != null) {
            mainMenuButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        }
        pauseQuitButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-background-radius: 25;");
        paddle.setStyle("-fx-fill: linear-gradient(to right, #3498db, #2980b9); -fx-stroke: #2c3e50; -fx-stroke-width: 2;");
        levelTransitionLabel.setStyle("-fx-font-size: 48px; -fx-font-weight: bold; -fx-text-fill: white; -fx-effect: dropshadow(gaussian, black, 10, 0, 2, 2);");
        pauseButton.setStyle("-fx-background-color: transparent;");
    }
    private void handleBallCollisions(Ball ball) {
        double scaledWidth = getScaledPaddleWidth();
        double scaledHeight = getScaledPaddleHeight();

        // 🧱 1. Paddle chính
        Rect paddleRect = new Rect(paddleX, paddleY, scaledWidth, scaledHeight);
        ball.checkCollisionWithShip(paddleRect);
        ball.checkSideCollisionWithPaddle(paddleRect);

        ball.checkCollisionWithBoundaries(0.0, 520.0, 0.0, 700.0);

        // 🧩 3. Nếu có Boss, kiểm tra va chạm với boss
        if (boss != null && !boss.isRemoved) {
            ball.checkCollisionWithBoss(boss);
        }

        // 🧱 4. Tìm viên gạch đầu tiên mà bóng va chạm (ưu tiên sớm nhất)
        Wall earliestHitWall = null;
        double earliestCollisionTime = Double.MAX_VALUE;

        for (int i = brickList.size() - 1; i >= 0; i--) {
            Wall wall = brickList.get(i);
            if (!wall.isRemoved && !wall.isExploding) {
                double collisionTime = testWallCollision(ball, wall);
                if (collisionTime >= 0 && collisionTime < earliestCollisionTime) {
                    earliestCollisionTime = collisionTime;
                    earliestHitWall = wall;
                }
            }
        }

        // 💥 5. Nếu có gạch va chạm sớm nhất → xử lý va chạm
        if (earliestHitWall != null) {
            if (ball.checkCollisionWithWall(earliestHitWall)) {
                if (!earliestHitWall.isRemoved && !earliestHitWall.isExploding) {
                    earliestHitWall.takeDamage();

                    // Âm thanh vỡ gạch
                    if (brickHitMedia != null) {
                        javafx.scene.media.MediaPlayer brickSound = new javafx.scene.media.MediaPlayer(brickHitMedia);
                        brickSound.setVolume(GlobalVolume.SFX);
                        brickSound.play();
                    }

                    // Cập nhật điểm & hiệu ứng nổ
                    if (earliestHitWall.health <= 0) {
                        score += earliestHitWall.scoreValue;
                        scoreLabel.setText("Score: " + score);
                        explosionEffects.add(new ExplosionEffect(
                                earliestHitWall.x + earliestHitWall.width / 2,
                                earliestHitWall.y + earliestHitWall.height / 2
                        ));
                        tryDropPowerup(earliestHitWall.x + earliestHitWall.width / 2, earliestHitWall.y);
                    }
                }

                // Cập nhật lại giao diện gạch
                updateBrickGrid();
            }
        }

        // 🔥 6. Cập nhật trạng thái các gạch đang nổ
        for (Wall wall : brickList) {
            if (wall.isExploding) {
                wall.updateExplosion();
            }
        }
    }


    private boolean checkCollisionTest(Ball ball, Wall wall) {
        double dx = ball.x - ball.prevX;
        double dy = ball.y - ball.prevY;

        double expandedLeft = wall.x - ball.radius;
        double expandedRight = wall.x + wall.getWidth() + ball.radius;
        double expandedTop = wall.y - ball.radius;
        double expandedBottom = wall.y + wall.getHeight() + ball.radius;

        double tEntryX, tExitX, tEntryY, tExitY;

        if (dx > 0) {
            tEntryX = (expandedLeft - ball.prevX) / dx;
            tExitX = (expandedRight - ball.prevX) / dx;
        } else if (dx < 0) {
            tEntryX = (expandedRight - ball.prevX) / dx;
            tExitX = (expandedLeft - ball.prevX) / dx;
        } else {
            tEntryX = Double.NEGATIVE_INFINITY;
            tExitX = Double.POSITIVE_INFINITY;
        }

        if (dy > 0) {
            tEntryY = (expandedTop - ball.prevY) / dy;
            tExitY = (expandedBottom - ball.prevY) / dy;
        } else if (dy < 0) {
            tEntryY = (expandedBottom - ball.prevY) / dy;
            tExitY = (expandedTop - ball.prevY) / dy;
        } else {
            tEntryY = Double.NEGATIVE_INFINITY;
            tExitY = Double.POSITIVE_INFINITY;
        }

        double tEntry = Math.max(tEntryX, tEntryY);
        double tExit = Math.min(tExitX, tExitY);

        return !(tEntry > tExit || tEntry < 0 || tEntry > 1);
    }

    private double calculateCollisionTime(Ball ball, Wall wall) {
        double dx = ball.x - ball.prevX;
        double dy = ball.y - ball.prevY;

        double expandedLeft = wall.x - ball.radius;
        double expandedRight = wall.x + wall.getWidth() + ball.radius;
        double expandedTop = wall.y - ball.radius;
        double expandedBottom = wall.y + wall.getHeight() + ball.radius;

        double tEntryX, tEntryY;

        if (dx > 0) {
            tEntryX = (expandedLeft - ball.prevX) / dx;
        } else if (dx < 0) {
            tEntryX = (expandedRight - ball.prevX) / dx;
        } else {
            tEntryX = Double.NEGATIVE_INFINITY;
        }

        if (dy > 0) {
            tEntryY = (expandedTop - ball.prevY) / dy;
        } else if (dy < 0) {
            tEntryY = (expandedBottom - ball.prevY) / dy;
        } else {
            tEntryY = Double.NEGATIVE_INFINITY;
        }

        return Math.max(tEntryX, tEntryY);
    }

    private void handleBallLost() {
        if (activeBalls.isEmpty()) {
            loseHealth(1);
            if (lives <= 0) {
                gameOver = true;
                playingScene.setVisible(false);
                gameOverScene.setVisible(true);
                gameOverTitleLabel.setText("GAME OVER");
                gameOverScoreLabel.setText("Your Score: " + score);

                currentScore = score;
                currentRound = round;
                gameLoop.stop();

                if (gameOverRestartButton != null) {
                    gameOverRestartButton.setDisable(false);
                }
                if (gameOverMenuButton != null) {
                    gameOverMenuButton.setDisable(false);
                }
                checkHighScore();
            } else {
                ballReleased = false;
                resetBallsToPaddle();
            }
        }
    }

    private void render() {
        this.gc.setFill(Color.web("#0A0A2A"));
        this.gc.fillRect(0.0, 0.0, 520.0, 700.0);

        for (StarParticle star : this.starParticles) {
            star.draw(this.gc);
        }

        for (Wall wall : this.brickList) {
            if (!wall.isRemoved && !wall.isExploding) {
                Image currentFrame = wall.getCurrentFrame();
                if (currentFrame != null) {
                    gc.drawImage(currentFrame, wall.x, wall.y, wall.width, wall.height);
                }
            }
        }

        for (ExplosionEffect explosion : this.explosionEffects) {
            explosion.draw(this.gc);
        }

        for (Item item : itemList) {
            item.render(gc);
        }

        for (Bullet bullet : bullets) {
            bullet.render(gc);
        }
        this.drawSpaceship(this.paddleX, this.paddleY, this.paddle.getWidth(), this.paddle.getHeight());

        for (Ball ball : activeBalls) {
            drawPlasmaBall(ball.x, ball.y, ball.radius);
        }

        renderHealthOverlay();
    }
    private void drawSpaceship(double x, double y, double width, double height) {
        try {
            String imagePath = "/com/example/arkanoid1/images/paddle.png";
            Image paddleImage = new Image(Objects.requireNonNull(
                    getClass().getResource(imagePath)).toExternalForm()
            );

            double scaledWidth = getScaledPaddleWidth();
            double scaledHeight = getScaledPaddleHeight();

            // ✨ Hiệu ứng nháy: chỉ thay đổi opacity của paddle
            if (paddleBlinking) {
                long elapsed = System.currentTimeMillis() - blinkStartTime;
                double blinkPhase = (elapsed / 100.0) % 2; // nháy 10 lần/giây

                if (blinkPhase < 1.0) {
                    gc.setGlobalAlpha(0.4); // Paddle mờ đi
                } else {
                    gc.setGlobalAlpha(1.0); // Paddle sáng lại
                }

                if (elapsed > BLINK_DURATION) {
                    paddleBlinking = false;
                    gc.setGlobalAlpha(1.0); // Reset về bình thường
                }
            }

            // Vẽ paddle chính
            gc.drawImage(paddleImage, paddleX, paddleY, scaledWidth, scaledHeight);

            // Reset alpha về bình thường cho các vật khác
            gc.setGlobalAlpha(1.0);

            // 🔫 Vẽ 2 khẩu súng luôn gắn cố định
            try {
                Image gunImg = new Image(getClass().getResource("/com/example/arkanoid1/images/gun.png").toExternalForm());

                double gunWidth = 10;
                double gunHeight = 13;
                double gunY = paddleY - gunHeight + 14;

                // súng trái
                gc.drawImage(gunImg, paddleX + 1, gunY, gunWidth, gunHeight);
                // súng phải
                gc.drawImage(gunImg, paddleX + scaledWidth - gunWidth - 1, gunY, gunWidth, gunHeight);
            } catch (Exception e) {
                System.out.println("⚠ Không tìm thấy gun.png");
            }

        } catch (Exception e) {
            System.out.println("Lỗi tải ảnh paddle: " + e.getMessage());
            double scaledWidth = getScaledPaddleWidth();
            double scaledHeight = getScaledPaddleHeight();
            gc.setFill(Color.RED);
            gc.fillRect(paddleX, paddleY, scaledWidth, scaledHeight);
        }
    }
    private double getScaledPaddleWidth() {
        return actualPaddleWidth * paddleScale;
    }

    private double getScaledPaddleHeight() {
        return actualPaddleHeight;

    }
    private void drawFallbackPaddle(double x, double y, double width, double height) {
        this.gc.setFill(Color.web("#4FC3F7"));
        this.gc.fillRect(x, y, width, height);
        this.gc.setFill(Color.web("#FF6D00"));
        this.gc.fillRect(x + width / 4.0, y + height, width / 2.0, height / 3.0);
        this.gc.setFill(Color.web("#80DEEA"));
        this.gc.fillRect(x + width / 3.0, y - height / 4.0, width / 3.0, height / 4.0);
        this.gc.setStroke(Color.web("#0277BD"));
        this.gc.setLineWidth(2.0);
        this.gc.strokeRect(x, y, width, height);
    }

    private void drawPlasmaBall(double x, double y, double radius) {
        this.gc.setFill(Color.web("#FF4081"));
        this.gc.fillOval(x - radius, y - radius, 2.0 * radius, 2.0 * radius);
        this.gc.setFill(Color.web("#FF80AB"));
        this.gc.fillOval(x - radius / 2.0, y - radius / 2.0, radius, radius);
        this.gc.setStroke(Color.web("#F50057"));
        this.gc.setLineWidth(1.0);
        this.gc.strokeOval(x - radius - 1.0, y - radius - 1.0, 2.0 * radius + 2.0, 2.0 * radius + 2.0);
    }

    private void drawEnemyShip(double x, double y, double width, double height, String shipType) {
        Color baseColor = this.getShipColor(shipType);
        Color detailColor = this.getShipDetailColor(shipType);

        this.gc.setFill(baseColor);
        this.gc.fillRect(x, y, width, height);
        switch (shipType) {
            case "silver":
                this.gc.setFill(detailColor);
                this.gc.fillRect(x + 5, y + 5, width - 10, height - 10);
                break;
            case "black":
                this.gc.setStroke(Color.RED);
                this.gc.setLineWidth(2.0);
                this.gc.strokeRect(x + 2, y + 2, width - 4, height - 4);
                break;
        }

        this.gc.setStroke(detailColor);
        this.gc.setLineWidth(1.0);
        this.gc.strokeRect(x, y, width, height);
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
            default -> {
                return Color.GRAY;
            }
        }
    }

    private void loadScores() {
        this.scoreList.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader("High Scores.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    try {
                        this.scoreList.add(new Score(line));
                    } catch (Exception e) {
                        System.out.println("Bỏ qua dòng không hợp lệ: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Không tìm thấy file high scores, sẽ tạo mới");
        }

        Collections.sort(this.scoreList, this.comparator);
        if (this.scoreList.isEmpty()) {
            initializeDefaultScores();
        }
    }

    private void initializeDefaultScores() {
        if (this.scoreList.isEmpty()) {
            int[] defaultScores = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            for (int score : defaultScores) {
                this.scoreList.add(new Score(score, "01 JAN"));
            }
            Collections.sort(this.scoreList, this.comparator);
            this.saveScores();
            System.out.println("Đã khởi tạo high scores mặc định");
        }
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
        Score newScore = new Score(this.score);
        this.scoreList.add(newScore);
        Collections.sort(this.scoreList, this.comparator);
        if (this.scoreList.size() > 10) {
            this.scoreList.remove(this.scoreList.size() - 1);
        }

        this.saveScores();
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
    private double testWallCollision(Ball ball, Wall wall) {
        double dx = ball.x - ball.prevX;
        double dy = ball.y - ball.prevY;

        double expandedLeft = wall.x - ball.radius;
        double expandedRight = wall.x + wall.getWidth() + ball.radius;
        double expandedTop = wall.y - ball.radius;
        double expandedBottom = wall.y + wall.getHeight() + ball.radius;

        double tEntryX, tExitX, tEntryY, tExitY;

        if (dx > 0) {
            tEntryX = (expandedLeft - ball.prevX) / dx;
            tExitX = (expandedRight - ball.prevX) / dx;
        } else if (dx < 0) {
            tEntryX = (expandedRight - ball.prevX) / dx;
            tExitX = (expandedLeft - ball.prevX) / dx;
        } else {
            tEntryX = Double.NEGATIVE_INFINITY;
            tExitX = Double.POSITIVE_INFINITY;
        }

        if (dy > 0) {
            tEntryY = (expandedTop - ball.prevY) / dy;
            tExitY = (expandedBottom - ball.prevY) / dy;
        } else if (dy < 0) {
            tEntryY = (expandedBottom - ball.prevY) / dy;
            tExitY = (expandedTop - ball.prevY) / dy;
        } else {
            tEntryY = Double.NEGATIVE_INFINITY;
            tExitY = Double.POSITIVE_INFINITY;
        }

        double tEntry = Math.max(tEntryX, tEntryY);
        double tExit = Math.min(tExitX, tExitY);

        if (tEntry > tExit || tEntry < 0 || tEntry > 1) {
            return -1;
        }

        return tEntry;
    }
    private double testBossCollision(Ball ball, Boss boss) {
        double dx = ball.x - ball.prevX;
        double dy = ball.y - ball.prevY;

        double expandedLeft = boss.x - ball.radius;
        double expandedRight = boss.x + boss.width + ball.radius;
        double expandedTop = boss.y - ball.radius;
        double expandedBottom = boss.y + boss.height + ball.radius;

        double tEntryX, tExitX, tEntryY, tExitY;

        if (dx > 0) {
            tEntryX = (expandedLeft - ball.prevX) / dx;
            tExitX = (expandedRight - ball.prevX) / dx;
        } else if (dx < 0) {
            tEntryX = (expandedRight - ball.prevX) / dx;
            tExitX = (expandedLeft - ball.prevX) / dx;
        } else {
            tEntryX = Double.NEGATIVE_INFINITY;
            tExitX = Double.POSITIVE_INFINITY;
        }
        if (dy > 0) {
            tEntryY = (expandedTop - ball.prevY) / dy;
            tExitY = (expandedBottom - ball.prevY) / dy;
        } else if (dy < 0) {
            tEntryY = (expandedBottom - ball.prevY) / dy;
            tExitY = (expandedTop - ball.prevY) / dy;
        } else {
            tEntryY = Double.NEGATIVE_INFINITY;
            tExitY = Double.POSITIVE_INFINITY;
        }
        double tEntry = Math.max(tEntryX, tEntryY);
        double tExit = Math.min(tExitX, tExitY);

        if (tEntry > tExit || tEntry < 0 || tEntry > 1) {
            return -1;
        }
        return tEntry;
    }

    private void showBuffText(String text) {
        javafx.scene.text.Text popup = new javafx.scene.text.Text(text);
        popup.setFill(Color.YELLOW);
        popup.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        popup.setX(paddleX + getScaledPaddleWidth()/2 - 50);
        popup.setY(paddleY - 20);

        playingScene.getChildren().add(popup);

        javafx.animation.FadeTransition fade = new javafx.animation.FadeTransition(javafx.util.Duration.millis(800), popup);
        fade.setFromValue(1);
        fade.setToValue(0);
        fade.setOnFinished(e -> playingScene.getChildren().remove(popup));
        fade.play();
    }
    /**
     * Reset toàn bộ hiệu ứng buff (paddle, shooting, speed...) về trạng thái ban đầu.
     */
    private void resetAllBuffs() {
        shootingActive = false;
        shootingEndTime = 0;
        bullets.clear();

        isPaddleExpanded = false;
        expandEndTime = 0;
        isPaddleShrunk = false;
        shrinkEndTime = 0;
        paddleScale = 1.45;
        targetPaddleScale = 1.45;
        paddleBlinking = false;

        isSpeedBuffActive = false;
        BALL_SPEED = BallSpeed1;
        originalBallSpeed = 0;
    }

    private boolean isMusicOn = true;
    @FXML
    private void settingsButtonAction() {
        playClickSound();
        menuScene.setVisible(false);
        settingsScene.setVisible(true);
    }

    @FXML
    private void settingsBackAction() {
        playClickSound();
        settingsScene.setVisible(false);
        menuScene.setVisible(true);
    }

    @FXML
    private void toggleMusic() {
        isMusicOn = !isMusicOn;
        if (isMusicOn) {
            musicToggleButton.setText("ON");
            musicToggleButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 15;");
            if (backgroundMusic != null) backgroundMusic.play();
            if (inGameMusic != null && playingScene.isVisible()) inGameMusic.play();
        } else {
            musicToggleButton.setText("OFF");
            musicToggleButton.setStyle("-fx-background-color: #7f8c8d; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 15;");
            if (backgroundMusic != null) backgroundMusic.stop();
            if (inGameMusic != null) inGameMusic.stop();
        }
    }

}

