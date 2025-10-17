package edu.tric.danielyoo.Graphics;

import edu.tric.danielyoo.Model.BoardNode;
import edu.tric.danielyoo.Shared.GameplayConstants;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Board {
    private GraphicsContext gc;
    private int width;
    private int height;
    private int cellSize;
    //comp feels right here
    private Canvas canvas;
    
    //just a dumb class that will display exactly what it receives, shouldn't hold state regarding what nodes it has because it will be passed in
    public Board(int width, int height, int cellSize){
        this.canvas = new Canvas(cellSize * width, cellSize * height);
        this.cellSize = cellSize;
        this.width = width;
        this.height = height;
        this.gc = canvas.getGraphicsContext2D();
        gc.setFill(GameplayConstants.BACKGROUND_COLOR);  
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    //expose this so the app can mount the canvas to root
    public Canvas getCanvas(){
        return this.canvas;
    }

    //this assumes that dataNodes is the same size as our board nodes; as we're using similar construction, this assumption should be good
    public void draw(BoardNode[][] dataNodes){
        gc.setFill(GameplayConstants.BACKGROUND_COLOR);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (int r = 0; r < this.height; r++) {
            for (int c = 0; c < this.width; c++) {
                BoardNode dataNode = dataNodes[c][r];
                Color color = dataNode.getColor();
                gc.setFill(color);
                gc.fillRect(c * this.cellSize, r * this.cellSize, this.cellSize, this.cellSize);
                gc.setStroke(GameplayConstants.CELL_BORDER_COLOR);
                //stroke only 2+ so that the top is visibly where you bust out) but only for the actual game board, not preview
                if (!(this.width == GameplayConstants.WIDTH && this.height == GameplayConstants.HEIGHT) || 
                    (r >= 2 || dataNode.isOccupied())){
                    gc.strokeRect(c * this.cellSize, r * this.cellSize, this.cellSize, this.cellSize);
                }
            }
        }
    }
}
