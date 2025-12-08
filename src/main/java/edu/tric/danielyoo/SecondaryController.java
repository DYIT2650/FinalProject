package edu.tric.danielyoo;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import edu.tric.danielyoo.Graphics.BagPreview;
import edu.tric.danielyoo.Graphics.Board;
import edu.tric.danielyoo.Graphics.GameStatsPanel;
import edu.tric.danielyoo.Graphics.PreviewFrame;
import edu.tric.danielyoo.Graphics.TextFeed;
import edu.tric.danielyoo.Model.TetrisGame;
import edu.tric.danielyoo.Shared.GameplayConstants;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class SecondaryController implements Initializable {
    @FXML
    private VBox root;

    private Board board;
    private TetrisGame game;
    private GameStatsPanel statsPanel;
    private PreviewFrame previewFrame;
    private TextFeed textFeed;
    private BagPreview bagPreview;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.board = new Board(GameplayConstants.WIDTH, GameplayConstants.HEIGHT, GameplayConstants.CELL_SIZE);
        this.game = new TetrisGame(() -> this.board.draw(this.game.getGameBoard().getNodes()));

        this.statsPanel = new GameStatsPanel();
        this.statsPanel.bindToGame(this.game);

        this.previewFrame = new PreviewFrame();
        this.previewFrame.bindToGame(this.game);

        this.bagPreview = new BagPreview();
        this.bagPreview.bindToGame(this.game);

        this.textFeed = new TextFeed();
        this.textFeed.bindToGame(game);

        VBox leftPanel = new VBox(10);
        leftPanel.getChildren().addAll(this.previewFrame.getCanvas(), this.statsPanel.getPanel(), this.textFeed.getLabel());

        HBox mainLayout = new HBox(20);
        mainLayout.getChildren().addAll(leftPanel, this.board.getCanvas(), this.bagPreview.getPanel());
        this.root.getChildren().add(mainLayout);

        App.getScene().setOnKeyPressed(this::handleKeyPress);
        App.getScene().setOnKeyReleased(this::handleKeyRelease);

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

    @FXML
    public void cleanup() throws IOException {
        App.getScene().setOnKeyPressed(null);
        App.getScene().setOnKeyReleased(null);
        this.game.stop();
    }
}
