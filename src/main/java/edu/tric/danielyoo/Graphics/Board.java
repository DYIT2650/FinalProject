package edu.tric.danielyoo.Graphics;

import edu.tric.danielyoo.Shared.Shape;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Board {
    private int CELL_SIZE = 20;
    private int ROWS = 20;
    private int COLUMNS = 10;
    private Canvas canvas = new Canvas(CELL_SIZE * 10, CELL_SIZE * 20);
    private GraphicsContext gc;
    private Node[][] nodes;

    
    public Board(){
        this.gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLACK);  // or whatever color you want
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        nodes = new Node[ROWS][COLUMNS];
        for (int i = 0; i < ROWS; i++){
            for (int j = 0; j < COLUMNS; j++){
                Node node = new Node(i, j);
                this.nodes[i][j] = node;
                if (i > 5){
                    node.occupy(Shape.J);
                }
            }
        }
    }

    public Canvas getCanvas(){
        return this.canvas;
    }

    public void draw(){
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLUMNS; c++) {
                gc.setFill(nodes[r][c].getShape().getColor());
                gc.fillRect(c * CELL_SIZE, r * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                gc.setStroke(Color.GRAY);
                gc.strokeRect(c * CELL_SIZE, r * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }
    }
    
    public Node getNode(int row, int col) {
        return nodes[row][col];
    }
}
