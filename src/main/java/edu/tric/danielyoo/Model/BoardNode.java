package edu.tric.danielyoo.Model;

import edu.tric.danielyoo.Shared.Shape;
import edu.tric.danielyoo.Shared.Vector2;
import javafx.scene.paint.Color;

public class BoardNode {
    private boolean occupied;
    private Shape shape;
    private Vector2 position;

    public BoardNode(int x, int y) {
        this.occupied = false;
        this.shape = null;
        this.position = new Vector2(x, y);
    }

    public boolean isOccupied() {
        return occupied;
    }

    public Vector2 getPosition() {
        return this.position;
    }

    public Color getColor(){
        if (this.occupied){
            return this.shape.getColor();
        }
        return Color.WHITE;
    }

    public void occupy(Shape shape) {
        if (shape != null) {
            this.occupied = true;
            this.shape = shape;
        } else {
            this.occupied = false;
            this.shape = null;
        }
    }

    public Shape getShape() {
        return this.shape;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BoardNode v2 = (BoardNode) obj;
        return this.position.equals(v2.getPosition());
    }
}
