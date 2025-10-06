package edu.tric.danielyoo.Model;

import edu.tric.danielyoo.Shared.Shape;
import edu.tric.danielyoo.Shared.Vector2;

public class BoardNode {
    private boolean occupied = false;
    private Shape shape = null;
    private boolean isShadow = false;
    private Vector2 position;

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

    public void occupy(Shape shape, boolean isShadow) {
        if (shape != null) {
            if (shape == Shape.X) {
                this.occupied = true;
                this.shape = shape;
                return;
            }
            if (!isShadow) {
                this.occupied = true;
                this.shape = shape;
                this.isShadow = false;
            } else {
                this.shape = shape;
                this.isShadow = true;
                this.occupied = false;
            }
        } else {
            this.occupied = false;
            this.shape = null;
        }
    }

    public Shape getShape() {
        return shape;
    }

    public boolean isShadow() {
        return this.isShadow;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BoardNode v2 = (BoardNode) obj;
        return this.position.equals(v2.getPosition());
    }
}
