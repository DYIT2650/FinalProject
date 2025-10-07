package edu.tric.danielyoo.Model;

import edu.tric.danielyoo.Shared.GameplayConstants;
import edu.tric.danielyoo.Shared.Shape;
import edu.tric.danielyoo.Shared.Vector2;
import javafx.scene.paint.Color;

public class BoardNode {
    private boolean occupied;
    private Shape shape;
    private Vector2 position;
    private boolean isShadow;

    public boolean isShadow() {
        return isShadow;
    }

    public BoardNode(int x, int y) {
        this.occupied = false;
        this.shape = null;
        this.isShadow = false;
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
            Color color = this.shape.getColor();
            //shadow should look transparent, we'll adjust it here
            if (this.isShadow) {
                color = color.deriveColor(0, 1, 1, 0.3);
            }
            return color;
        }
        return GameplayConstants.DEFAULT_CELL_COLOR;
    }

    public void occupy(Shape shape, boolean isShadow) {
        if (shape != null) {
            this.occupied = true;
            this.shape = shape;
            this.isShadow = isShadow;
        } else {
            this.occupied = false;
            this.shape = null;
            this.isShadow = false;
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
