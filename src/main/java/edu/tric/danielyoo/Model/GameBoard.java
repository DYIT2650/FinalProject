package edu.tric.danielyoo.Model;

import edu.tric.danielyoo.Shared.GameplayConstants;
import edu.tric.danielyoo.Shared.Vector2;

public class GameBoard {
    BoardNode[][] nodes;
    private final int WIDTH = GameplayConstants.WIDTH;
    private final int HEIGHT = GameplayConstants.HEIGHT;

    public GameBoard(){
        this.nodes = new BoardNode[WIDTH][HEIGHT];
        for (int i = 0; i < WIDTH; i++){
            for (int j = 0; j < HEIGHT; j++){
                BoardNode node = new BoardNode(i, j);
                this.nodes[i][j] = node;
            }
        }
    }
    
    public BoardNode getNode(Vector2 position){
        if ((position.getX() < 0) ||
            (position.getY() < 0) ||
            (position.getX() >= WIDTH) ||
            (position.getY() >= HEIGHT)){
            return null;
        }
        return this.nodes[position.getX()][position.getY()];
    }

    //all methods to get a node should be consistent?
    public BoardNode getSpawnNode(){
        return getNode(new Vector2(WIDTH/2, 2));
    }

    public BoardNode getSecondSpawNode(){
        return getNode(new Vector2(WIDTH/2, 3));
    }

    public BoardNode[][] getNodes(){
        return this.nodes;
    }
}
