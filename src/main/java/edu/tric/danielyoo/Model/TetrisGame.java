package edu.tric.danielyoo.Model;

import edu.tric.danielyoo.Shared.GameplayConstants;
import edu.tric.danielyoo.Shared.Shape;
import edu.tric.danielyoo.Shared.Vector2;
import javafx.animation.AnimationTimer;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.ArrayList;

public class TetrisGame {
    private GameBoard gameBoard;
    private Tetra currentTetra;
    private Bag bag;
    private boolean isRunning;
    private boolean isPaused;

    //we want IntegerProperties so they're bindable - event driven to listen to from the higher class so we can fire updates without coupling the board to the data
    private IntegerProperty score;
    private IntegerProperty level;
    private IntegerProperty linesCleared;
    private IntegerProperty combo;
    private IntegerProperty backToBack;
    private StringProperty actionNotification;

    private static final int BUFFER_FRAMES = 30;
    private static final int MAX_ROTATIONS = 15;
    private static final int MAX_LEVEL = 15;
    private static final int LINES_PER_LEVEL = 10;
    private static final double BASE_SPEED = 0.5;

    private int buffer;
    private int rotationCount;
    private long lastDropTime;
    private long lastMoveTime;
    private double dropInterval;

    private boolean leftHold;
    private boolean rightHold;
    private boolean quickDrop;
    private long leftDelayStart;
    private long rightDelayStart;
    private static final long HOLD_DELAY_MS = 200;
    private static final long HOLD_INTERVAL_MS = 50;

    public static final Vector2 LEFT = new Vector2(-1, 0);
    public static final Vector2 RIGHT = new Vector2(1, 0);
    public static final Vector2 DOWN = new Vector2(0, 1);

    private AnimationTimer gameLoop;
    private Runnable renderCallback;

    //pass in a callback to update the board visual on frame update, so we dont need to hold a reference to the visual itself to separate concerns
    public TetrisGame(Runnable renderCallback) {
        this.renderCallback = renderCallback;
        this.gameBoard = new GameBoard();
        this.bag = new Bag();
        this.initSettings();
        this.setupGameLoop();
    }

    private void initSettings() {
        this.score = new SimpleIntegerProperty(0);
        this.level = new SimpleIntegerProperty(1);
        this.linesCleared = new SimpleIntegerProperty(0);
        this.combo = new SimpleIntegerProperty(0);
        this.backToBack = new SimpleIntegerProperty(0);
        this.actionNotification = new SimpleStringProperty("");
        this.buffer = BUFFER_FRAMES;
        this.rotationCount = 0;
        this.isRunning = false;
        this.isPaused = false;
        this.leftHold = false;
        this.rightHold = false;
        this.quickDrop = false;
        this.updateDropInterval();
    }

    private void updateDropInterval() {
        double speedFactor = 0.47 * this.level.get() / MAX_LEVEL;
        this.dropInterval = (BASE_SPEED - speedFactor) * 1_000_000_000L;
    }

    private void setupGameLoop() {
        this.gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (!isRunning || isPaused) {
                    renderCallback.run();
                    return;
                }

                if (leftHold && (now - leftDelayStart) >= HOLD_DELAY_MS * 1_000_000L) {
                    if ((now - lastMoveTime) >= HOLD_INTERVAL_MS * 1_000_000L) {
                        movePiece(LEFT);
                        lastMoveTime = now;
                    }
                } else if (rightHold && (now - rightDelayStart) >= HOLD_DELAY_MS * 1_000_000L) {
                    if ((now - lastMoveTime) >= HOLD_INTERVAL_MS * 1_000_000L) {
                        movePiece(RIGHT);
                        lastMoveTime = now;
                    }
                }

                if (quickDrop || (now - lastDropTime) >= dropInterval) {
                    if (!movePiece(DOWN)) {
                        if (buffer <= 0 || currentTetra == null) {
                            lockPiece();
                            lastDropTime = now;
                        } else {
                            buffer--;
                        }
                    } else {
                        addScore(1);
                        lastDropTime = now;
                    }
                }

                renderCallback.run();
            }
        };
    }

    public void start() {
        if (!this.isRunning) {
            this.isRunning = true;
            this.isPaused = false;
            this.lastDropTime = System.nanoTime();
            this.lastMoveTime = System.nanoTime();
            this.newPiece();
            this.gameLoop.start();
        }
    }

    public void pause() {
        this.isPaused = !this.isPaused;
        this.leftHold = false;
        this.rightHold = false;
        this.quickDrop = false;
    }

    public void stop() {
        this.isRunning = false;
        this.gameLoop.stop();
    }

    public void restart() {
        this.stop();
        this.gameBoard = new GameBoard();
        this.bag.reset();
        this.currentTetra = null;
        this.initSettings();
        this.start();
    }

    public boolean newPiece() {
        this.buffer = BUFFER_FRAMES;
        this.rotationCount = 0;

        Shape nextShape = this.bag.getNextPiece();
        this.currentTetra = new Tetra(nextShape, this.gameBoard, false);

        boolean canSpawn = this.currentTetra.init(this.gameBoard);
        if (!canSpawn) {
            this.currentTetra.destroy();

            this.currentTetra = new Tetra(nextShape, this.gameBoard, true);
            canSpawn = this.currentTetra.init(this.gameBoard);

            if (!canSpawn) {
                this.gameOver();
                return false;
            }
        }

        return true;
    }

    public boolean movePiece(Vector2 direction) {
        if (this.currentTetra == null) return false;
        return this.currentTetra.tryMove(direction, this.gameBoard);
    }

    public boolean rotatePiece(int angle) {
        if (this.isPaused || this.currentTetra == null) return false;

        boolean success = this.currentTetra.tryRotation(angle, this.gameBoard);
        if (success && this.rotationCount < MAX_ROTATIONS) {
            this.buffer = BUFFER_FRAMES;
            this.rotationCount++;
        }
        return success;
    }

    public void hardDrop() {
        if (this.isPaused || this.currentTetra == null) return;

        int dropDistance = 0;
        while (this.currentTetra.tryMove(DOWN, this.gameBoard)) {
            dropDistance++;
        }

        this.addScore(dropDistance * 2);
        this.lockPiece();
        this.quickDrop = false;
    }

    public void setQuickDrop(boolean enabled) {
        this.quickDrop = enabled;
    }

    public void swapPiece() {
        if (this.isPaused || this.currentTetra == null) return;
        if (!this.bag.canSwap()) return;

        Shape heldShape = this.bag.replaceSwapPiece(this.currentTetra.getShape());

        this.currentTetra.destroy();
        this.currentTetra = null;

        if (heldShape != null) {
            this.currentTetra = new Tetra(heldShape, this.gameBoard, false);
            if (!this.currentTetra.init(this.gameBoard)) {
                this.currentTetra.destroy();
                this.currentTetra = new Tetra(heldShape, this.gameBoard, true);
                this.currentTetra.init(this.gameBoard);
            }
        } else {
            this.newPiece();
        }
    }

    private void lockPiece() {
        if (this.currentTetra == null) return;

        this.currentTetra.solidify();
        this.bag.resetSwappable();
        this.checkLines(this.currentTetra);
        this.currentTetra = null;

        if (!this.newPiece()) {
            this.gameOver();
        }

        this.quickDrop = false;
    }

    private void checkLines(Tetra tetra) {
        if (tetra == null) return;

        ArrayList<Integer> linesToCheck = new ArrayList<>();
        ArrayList<Integer> linesToClear = new ArrayList<>();

        //when placing, add each unique Y of the tetra to see if clear is necessary
        for (BoardNode node : tetra.getNodes()) {
            int nodeY = node.getPosition().getY();
            if (!linesToCheck.contains(nodeY)) {
                linesToCheck.add(nodeY);
            }
        }

        //check each line to clear 
        for (int line : linesToCheck) {
            boolean clearing = true;
            for (int x = 0; x < GameplayConstants.WIDTH; x++) {
                BoardNode node = this.gameBoard.getNode(new Vector2(x, line));
                if (node == null || !node.isOccupied()) {
                    clearing = false;
                    break;
                }
            }
            if (clearing) {
                linesToClear.add(line);
            }
        }

        //failure condition
        if (linesToClear.isEmpty()) {
            this.combo.set(0);
            return;
        }

        //need to sort in order for it to cascade properly (low to high, since Y increases downward)
        linesToClear.sort((a, b) -> a - b);

        int multiplier = 0;
        int lineCount = linesToClear.size();

        boolean tSpun = tetra.isTSpin();
        //stop at 3 because it's literally impossible to get more than 3 in a tspin
        if (tSpun){
            String linesCleared = "";
            if (lineCount == 1){
                linesCleared = "Single";
            }else if (lineCount == 2){
                linesCleared = "Double";
            }else{
                linesCleared = "Triple";
            }
            String output = String.format("%s-Spin %s!", tetra.getShape().getName(), linesCleared);
            this.actionNotification.set(output);
        }

        if (lineCount == 1) {
            multiplier = tSpun ? 800 : 100;
        } else if (lineCount == 2) {
            multiplier = tSpun ? 1200 :  300;
        } else if (lineCount == 3) {
            multiplier = tSpun ? 1600 :  500;
        } else if (lineCount == 4) {
            multiplier = 800; //refer to above
        }

        int addedScore = multiplier * this.level.get();

        if (tSpun || lineCount == 4){
            backToBack.add(1);
            if (this.actionNotification.get().isEmpty()) {
                this.actionNotification.set("Back to back!");
            } else {
                this.actionNotification.set(this.actionNotification.get() + " B2B!");
            }
        }else{
            backToBack.set(0);
        }

        for (int yStart : linesToClear) {
            for (int y = yStart; y > 0; y--) {
                for (int x = 0; x < GameplayConstants.WIDTH; x++) {
                    Vector2 currentVector = new Vector2(x, y);
                    Vector2 newVector = new Vector2(x, y - 1);
                    BoardNode currentNode = this.gameBoard.getNode(currentVector);
                    BoardNode newNode = this.gameBoard.getNode(newVector);
                    if (currentNode != null && newNode != null) {
                        currentNode.occupy(newNode.getShape(), false);
                    }
                }
            }
            for (int x = 0; x < GameplayConstants.WIDTH; x++) {
                BoardNode topNode = this.gameBoard.getNode(new Vector2(x, 0));
                if (topNode != null) {
                    topNode.occupy(null, false);
                }
            }
        }

        this.combo.set(this.combo.get() + 1);
        if (this.combo.get() > 1) {
            addedScore += 50 * this.combo.get() * this.level.get();
        }

        this.linesCleared.set(this.linesCleared.get() + lineCount);
        if (this.linesCleared.get() >= LINES_PER_LEVEL && this.level.get() < MAX_LEVEL) {
            this.linesCleared.set(this.linesCleared.get() - LINES_PER_LEVEL);
            this.level.set(this.level.get() + 1);
            this.updateDropInterval();
        }

        this.addScore(addedScore);
    }

    private void addScore(int points) {
        this.score.set(this.score.get() + points);
    }

    private void gameOver() {
        this.stop();
    }

    //maybe we should've broken this out into an action handler but kinda overkill
    public void onLeftPressed() {
        if (this.isPaused) return;
        this.leftHold = true;
        this.leftDelayStart = System.nanoTime();
        this.movePiece(LEFT);
    }

    public void onLeftReleased() {
        this.leftHold = false;
    }

    public void onRightPressed() {
        if (this.isPaused) return;
        this.rightHold = true;
        this.rightDelayStart = System.nanoTime();
        this.movePiece(RIGHT);
    }

    public void onRightReleased() {
        this.rightHold = false;
    }

    public void onDownPressed() {
        if (this.isPaused) return;
        this.quickDrop = true;
    }

    public void onDownReleased() {
        this.quickDrop = false;
    }

    public GameBoard getGameBoard() {
        return this.gameBoard;
    }

    public IntegerProperty scoreProperty() {
        return this.score;
    }
    public IntegerProperty levelProperty() {
        return this.level;
    }

    public IntegerProperty linesClearedProperty() {
        return this.linesCleared;
    }

    public IntegerProperty comboProperty() {
        return this.combo;
    }

    public StringProperty actionNotificationProperty() {
        return this.actionNotification;
    }

    public boolean isRunning() {
        return this.isRunning;
    }

    public Bag getBag() {
        return this.bag;
    }
}
