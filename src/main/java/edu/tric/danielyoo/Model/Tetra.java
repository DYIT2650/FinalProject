package edu.tric.danielyoo.Model;

import edu.tric.danielyoo.Shared.Shape;
import edu.tric.danielyoo.Shared.Vector2;
import edu.tric.danielyoo.Shared.Wallkick;

import java.util.ArrayList;

public class Tetra {
    private Shape shape;

    private ArrayList<BoardNode> nodes;
    private BoardNode centralNode;
    private Shadow shadow;
    private int rotation;
    private boolean tSpun;

    //We don't change the nodes yet, because we get the nodes it would spawn and then outside this class, we would call init() once we know those nodes aren't occupied already
    public Tetra(Shape shape, GameBoard gameboard, boolean useSecondarySpawn) {
        this.shape = shape;
        this.rotation = 0;
        this.tSpun = false;
        this.centralNode = null;
        this.nodes = new ArrayList<BoardNode>();
        Vector2 initialNodePosition = useSecondarySpawn
            ? gameboard.getSecondSpawNode().getPosition()
            : gameboard.getSpawnNode().getPosition();
        for (Vector2 coordinate : shape.getCoordinates()){
            BoardNode node = gameboard.getNode(coordinate.add(initialNodePosition));
            if (node == null) {
                throw new IllegalStateException("Piece spawned out of bounds");
            }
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
            if (lookAtNode == null || (!containsNode(lookAtNode) && lookAtNode.isOccupied() && !lookAtNode.isShadow())){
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

    //we will be implementing the SRS algorithm. for more information, the algorithm is described here: https://harddrop.com/wiki/SRS
    public boolean tryRotation(int rotationMultiplier, GameBoard gameboard){
        if (this.shape == Shape.O){
            return false;
        }
        this.tSpun = false;
        int desiredRotation = normalizeRotation(this.rotation + rotationMultiplier);
        Vector2[][] wallkickVectors = this.shape == Shape.I ? Wallkick.I_ROTATION_VECTORS.getVectors() : Wallkick.ROTATION_VECTORS.getVectors();
        Vector2[] currentTests = wallkickVectors[this.rotation];

        for (int i = 0; i < currentTests.length; i++){
            Vector2 rotationVector = currentTests[i].subtract(wallkickVectors[desiredRotation][i]);
            if (rotate(rotationVector, rotationMultiplier, gameboard)){
                if (this.shape == Shape.T) {
                    this.tSpun = checkTSpin(gameboard);
                }
                return true;
            }
        }
        return false;
    }

    //we're breaking this out into a seperate method to return a boolean so we can test for t-spinning after rotation is success
    //for more information on t-spin: https://harddrop.com/wiki/T-Spin
    private boolean rotate(Vector2 rotationVector, int directionMultiplier, GameBoard gameBoard){
        ArrayList<BoardNode> newNodes = new ArrayList<>();
        BoardNode potentialCentralNode = null;

        //apply wallkick offset to center of rotation
        Vector2 centerOfRotation = this.centralNode.getPosition().add(rotationVector);

        for (BoardNode node : this.nodes){
            //try out wallkick offset to node
            Vector2 nodePosition = node.getPosition().add(rotationVector);

            //2D rotation: (x', y') = (cx + (y-cy)*dir, cy - (x-cx)*dir) with inverted Y-axis
            int dx = centerOfRotation.getX() - nodePosition.getX();
            int dy = centerOfRotation.getY() - nodePosition.getY();
            Vector2 rotatedPosition = new Vector2(
                centerOfRotation.getX() + (dy * directionMultiplier),
                centerOfRotation.getY() - (dx * directionMultiplier)
            );

            //check if rotated position is valid
            BoardNode lookAtNode = gameBoard.getNode(rotatedPosition);
            if (lookAtNode == null || (!containsNode(lookAtNode) && lookAtNode.isOccupied() && !lookAtNode.isShadow())){
                return false;
            }

            newNodes.add(lookAtNode);
            if (node.equals(this.centralNode)){
                potentialCentralNode = lookAtNode;
            }
        }
        //unoccupy old nodes
        for (int i = 0; i < this.nodes.size(); i++){
            BoardNode node = this.nodes.get(i);
            node.occupy(null, false);
        }
        this.nodes = newNodes;
        
        //occupy new rotated nodes
        for (int i = 0; i < this.nodes.size(); i++){
            BoardNode node = this.nodes.get(i);
            node.occupy(this.shape, false);
        }
        this.shadow.update(newNodes, gameBoard);
        this.rotation = normalizeRotation(this.rotation + directionMultiplier); //only adjust the rotation if it was successful
        this.centralNode = potentialCentralNode;
        return true;
    }

    private boolean containsNode(BoardNode testNode){
        for (int i = 0; i < this.nodes.size(); i++){
            BoardNode node = this.nodes.get(i);
            if (node.equals(testNode)){
                return true;
            }
        }
        return false;
    }

    private boolean checkTSpin(GameBoard gameBoard) {
        int filledCorners = 0;
        Vector2[] tSpinVectors = {
            new Vector2(-1, 1),
            new Vector2(1, -1),
            new Vector2(1, 1),
            new Vector2(-1, -1)
        };

        for (Vector2 tSpinVector : tSpinVectors) {
            Vector2 checkPos = this.centralNode.getPosition().add(tSpinVector);
            BoardNode lookAtNode = gameBoard.getNode(checkPos);
            if (lookAtNode == null || lookAtNode.isOccupied()) {
                filledCorners++;
            }
        }

        return filledCorners >= 3;
    }

    //since we're accessing the rotational vectors via array, we want to normalize the number from 0->3
    private int normalizeRotation(int r){
        if (r < 0){
            r = 3;
        }else if(r > 3){
            r = 0;
        }
        return r;
    }

    public void solidify() {
        this.shadow.destroy();
        for (BoardNode node : this.nodes) {
            node.occupy(this.shape, false);
        }
    }

    public void destroy(){
        this.shadow.destroy();
        for (BoardNode node : this.nodes) {
            node.occupy(null, false);
        }
    }

    public Shape getShape() {
        return shape;
    }

    public boolean isTSpin() {
        return this.tSpun;
    }

}
