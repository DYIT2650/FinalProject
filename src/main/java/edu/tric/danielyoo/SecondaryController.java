package edu.tric.danielyoo;

import java.net.URL;
import java.util.ResourceBundle;

import edu.tric.danielyoo.Graphics.Board;
import edu.tric.danielyoo.Model.Bag;
import edu.tric.danielyoo.Model.GameBoard;
import edu.tric.danielyoo.Model.Tetra;
import edu.tric.danielyoo.Shared.Shape;
import edu.tric.danielyoo.Shared.Vector2;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

public class SecondaryController implements Initializable {
    @FXML
    private VBox root;  // Add this field
    //TODO: we probably want to break out the actual model into its own Game class rather than gather all the components into this secondary controller
    private Board board = new Board();
    private GameBoard gameboard = new GameBoard();
    private Bag bag = new Bag();
    private Tetra currentPiece; //TODO: move this, we're just having it here for testing purposes

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        root.getChildren().add(board.getCanvas());
        App.getScene().setOnKeyPressed(this::handleKeyPress);
        update();
    }

    private Tetra spawnNewPiece(){
        Shape newShape = this.bag.getNextPiece();
        Tetra newTetra = new Tetra(newShape, this.gameboard);
        return newTetra;
    }

    private void update(){
        if (currentPiece == null){
            currentPiece = spawnNewPiece();
            boolean isSuccessfulSpawn = currentPiece.init(this.gameboard);
            if (!isSuccessfulSpawn){
                System.out.println("Lost Game!");
                //TODO: handle actual game loss here?
            }
        }
        board.draw(this.gameboard.getNodes());
    }

    private void handleKeyPress(KeyEvent e){
        switch (e.getCode()) {
            case A:
            case LEFT:
                this.currentPiece.tryMove(new Vector2(-1, 0), this.gameboard);
                break;
            case D:
            case RIGHT:
                this.currentPiece.tryMove(new Vector2(1, 0), this.gameboard);
                break;
            case U:
                this.currentPiece.tryRotation(1, this.gameboard);
                break;
            case I:
                this.currentPiece.tryRotation(-1, this.gameboard);
                break;
            default:
                System.out.println("UNDEFINED");
        }
        update();
    }

    public void cleanup(){
        App.getScene().setOnKeyPressed(null); 
    }
}