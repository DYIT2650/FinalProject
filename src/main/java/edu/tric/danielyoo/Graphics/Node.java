package edu.tric.danielyoo.Graphics;

import edu.tric.danielyoo.Shared.Shape;

public class Node {
    private int x, y;
    private Shape shape;
    private boolean isOccupied = false;

    public Node(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void occupy(Shape shape){
        this.shape = shape;
        this.isOccupied = true;
    }

    public boolean isOccupied(){
        return this.isOccupied;
    }

    public Shape getShape(){
        return this.shape;
    }

    public void clear(){
        this.isOccupied = false;
        this.shape = Shape.X;
    }
}
