package edu.tric.danielyoo;

import java.net.URL;
import java.util.ResourceBundle;

import edu.tric.danielyoo.Graphics.Board;
import edu.tric.danielyoo.Model.TetrisGame;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

public class SecondaryController implements Initializable {
    @FXML
    private VBox root;

    private Board board;
    private TetrisGame game;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.board = new Board();
        //honestly for some reason this feels kind of ugly, but might be the best way unless i can figure out a way for custom event emitter outside of observables
        this.game = new TetrisGame(() -> this.board.draw(this.game.getGameBoard().getNodes()));

        this.root.getChildren().add(this.board.getCanvas());
        App.getScene().setOnKeyPressed(this::handleKeyPress);
        App.getScene().setOnKeyReleased(this::handleKeyRelease);

        //TODO: connect these to UI components to update, there might be a better way than observables? 
        //could implement an eventbus pattern here but could be overkill and unnecessary, depends on exactly what we want to emit and consume. it would solve the first problem though
        this.game.scoreProperty().addListener((obs, oldVal, newVal) -> {
            System.out.println("Score changed: " + newVal);
        });

        this.game.levelProperty().addListener((obs, oldVal, newVal) -> {
            System.out.println("Level changed: " + newVal);
        });

        this.game.linesClearedProperty().addListener((obs, oldVal, newVal) -> {
            System.out.println("Lines cleared: " + newVal);
        });

        this.game.start();
        this.board.draw(this.game.getGameBoard().getNodes());
    }

    //maybe some sort of better mapping pattern is available here over a switch case
    private void handleKeyPress(KeyEvent e) {
        switch (e.getCode()) {
            case A:
            case LEFT:
                this.game.onLeftPressed();
                break;
            case D:
            case RIGHT:
                this.game.onRightPressed();
                break;
            case S:
            case DOWN:
                this.game.onDownPressed();
                break;
            case U:
                this.game.rotatePiece(-1);
                break;
            case I:
                this.game.rotatePiece(1);
                break;
            case UP:
            case W:
            case SPACE:
                this.game.hardDrop();
                break;
            case O:
            case SHIFT:
                this.game.swapPiece();
                break;
            case P:
                this.game.pause();
                break;
            case M:
                this.game.restart();
                break;
            default:
                break;
        }
    }

    private void handleKeyRelease(KeyEvent e) {
        switch (e.getCode()) {
            case A:
            case LEFT:
                this.game.onLeftReleased();
                break;
            case D:
            case RIGHT:
                this.game.onRightReleased();
                break;
            case S:
            case DOWN:
                this.game.onDownReleased();
                break;
            default:
                break;
        }
    }

    public void cleanup() {
        App.getScene().setOnKeyPressed(null);
        App.getScene().setOnKeyReleased(null);
        this.game.stop();
    }
}
