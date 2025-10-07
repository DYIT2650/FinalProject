package edu.tric.danielyoo.Graphics;

import edu.tric.danielyoo.Shared.Shape;
import edu.tric.danielyoo.Shared.Vector2;

//i dont htink i need this anymore?

public class Node {
    private Vector2 position;
    private boolean isOccupied = false;

    public Node(int x, int y){
        this.position = new Vector2(x, y);
        this.isOccupied = false;
    }

    public void occupy(Shape shape){
        this.isOccupied = true;
    }

    public Vector2 getPosition(){
        return this.position;
    }

    public boolean isOccupied(){
        return this.isOccupied;
    }

    public void clear(){
        this.isOccupied = false;
    }
}
