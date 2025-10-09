package edu.tric.danielyoo.Graphics;

import edu.tric.danielyoo.Model.BoardNode;
import edu.tric.danielyoo.Model.TetrisGame;
import edu.tric.danielyoo.Shared.Vector2;
import javafx.scene.canvas.Canvas;

public class PreviewFrame {
    private Board board;
    private final int width = 6;
    private final int height = 6;

    public PreviewFrame(){
        this.board = new Board(width, height);
    }

    public void bindToGame(TetrisGame game){
        game.getBag().heldPieceProperty().addListener((obs, oldShape, newShape) -> {
            //converting the shape into a small array of boardnodes in order to send it to board to draw it
            //maybe we should do this in the bag itself, or like a helper method that converts shapes directly to board nodes?
            //will move it if we ever need this functionality again
            BoardNode[][] shapeNodes = new BoardNode[width][height];

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    shapeNodes[x][y] = new BoardNode(x, y);
                }
            }

            if (newShape != null) {
                Vector2[] coords = newShape.getCoordinates();
                Vector2 center = new Vector2(width/2, height/2);

                for (Vector2 coord : coords) {
                    int x = center.getX() + coord.getX();
                    int y = center.getY() + coord.getY();

                    if (x >= 0 && x < width && y >= 0 && y < height) {
                        shapeNodes[x][y].occupy(newShape, false);
                    }
                }
            }

            this.board.draw(shapeNodes);
        });
    }

    public Canvas getCanvas(){
        return this.board.getCanvas();
    }
}
