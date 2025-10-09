package edu.tric.danielyoo;

import java.net.URL;
import java.util.ResourceBundle;

import edu.tric.danielyoo.Graphics.Board;
import edu.tric.danielyoo.Model.TetrisGame;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class SecondaryController implements Initializable {
    @FXML
    private VBox root;

    private Board board;
    private TetrisGame game;

    private Label scoreLabel;
    private Label levelLabel;
    private Label linesLabel;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.board = new Board();
        //honestly for some reason this feels kind of ugly, but might be the best way unless i can figure out a way for custom event emitter outside of observables
        this.game = new TetrisGame(() -> this.board.draw(this.game.getGameBoard().getNodes()));

        this.scoreLabel = new Label("Score: 0");
        this.levelLabel = new Label("Level: 1");
        this.linesLabel = new Label("Lines: 0");

        this.scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        this.levelLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        this.linesLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        //testing creating a side box
        VBox labelsBox = new VBox(10); 
        labelsBox.setPadding(new Insets(10));
        labelsBox.setPrefWidth(150); 
        labelsBox.setMinWidth(150);
        labelsBox.getChildren().addAll(this.scoreLabel, this.levelLabel, this.linesLabel);

        //add a second box and add the canvas to it from the board
        HBox mainLayout = new HBox(20); 
        mainLayout.getChildren().addAll(labelsBox, this.board.getCanvas());

        this.root.getChildren().add(mainLayout);

        App.getScene().setOnKeyPressed(this::handleKeyPress);
        App.getScene().setOnKeyReleased(this::handleKeyRelease);

        //bind the labels to emitted properties
        this.scoreLabel.textProperty().bind(
            Bindings.concat("Score: ", this.game.scoreProperty().asString())
        );
        this.levelLabel.textProperty().bind(
            Bindings.concat("Level: ", this.game.levelProperty().asString())
        );
        this.linesLabel.textProperty().bind(
            Bindings.concat("Lines: ", this.game.linesClearedProperty().asString())
        );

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
