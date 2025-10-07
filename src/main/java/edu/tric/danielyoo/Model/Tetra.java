package edu.tric.danielyoo.Model;

import edu.tric.danielyoo.Shared.Shape;
import edu.tric.danielyoo.Shared.Vector2;

import java.util.ArrayList;

public class Tetra {
    private Shape shape;

    private ArrayList<BoardNode> nodes;
    private BoardNode centralNode;
    private Shadow shadow;

    //We don't change the nodes yet, because we get the nodes it would spawn and then outside this class, we would call init() once we know those nodes aren't occupied already
    public Tetra(Shape shape, GameBoard gameboard) {
        this.shape = shape;
        this.centralNode = null;
        this.nodes = new ArrayList<BoardNode>();
        Vector2 initialNodePosition = gameboard.getSpawnNode().getPosition();
        for (Vector2 coordinate : shape.getCoordinates()){
            BoardNode node = gameboard.getNode(coordinate.add(initialNodePosition));
            this.nodes.add(node);
        }
        this.centralNode = this.nodes.get(0);
    }

    public boolean init(GameBoard gameBoard){
        boolean isSuccessful = true;
        for (int i = 0; i < this.nodes.size(); i++){
            BoardNode node = nodes.get(i);
            if (node.isOccupied()){
                isSuccessful = false;
            }
            node.occupy(this.shape, false);
        }
        this.shadow = new Shadow(this.shape);
        this.shadow.update(this.nodes, gameBoard);
        return isSuccessful;
    }

    public ArrayList<BoardNode> getNodes() {
        return nodes;
    }

    public boolean tryMove(Vector2 direction, GameBoard gameboard){
        ArrayList<BoardNode> newNodes = new ArrayList<BoardNode>();
        BoardNode potentialCentralNode = null;

        //go through and ensure that we can move into that position
        for (int i = 0; i < this.nodes.size(); i++){
            BoardNode node = this.nodes.get(i);
            BoardNode lookAtNode = gameboard.getNode(node.getPosition().add(direction));
            if (lookAtNode == null){
                return false;
            }
            newNodes.add(lookAtNode);
            if (node.equals(this.centralNode)){
                potentialCentralNode = lookAtNode;
            }
        }

        //loop through once more and unocupy old nodes
        for (int i = 0; i < this.nodes.size(); i++){
            BoardNode node = this.nodes.get(i);
            node.occupy(null, false);
            BoardNode newNode = newNodes.get(i);
            newNode.occupy(this.shape, false);
        }
        this.centralNode = potentialCentralNode;
        this.nodes = newNodes;

        //finally loop one more time to reoccupy the nodes
        for (int i = 0; i < this.nodes.size(); i++){
            BoardNode node = this.nodes.get(i);
            node.occupy(this.shape, false);
        }
        this.shadow.update(this.nodes, gameboard);
        return true;
    }

    public Shape getShape() {
        return shape;
    }

}
