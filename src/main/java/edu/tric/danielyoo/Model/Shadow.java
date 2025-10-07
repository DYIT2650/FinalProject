package edu.tric.danielyoo.Model;

import edu.tric.danielyoo.Shared.Shape;
import edu.tric.danielyoo.Shared.Vector2;
import java.util.ArrayList;

public class Shadow {
    private Shape shape;
    private ArrayList<BoardNode> shadowNodes;

    public Shadow(Shape shape) {
        this.shape = shape;
        this.shadowNodes = new ArrayList<BoardNode>();
    }

    public void update(ArrayList<BoardNode> currentNodes, GameBoard gameBoard) {
        clearNodes();
        this.shadowNodes = findShadowPosition(currentNodes, gameBoard);
        occupyShadowNodes();
    }

    private ArrayList<BoardNode> findShadowPosition(ArrayList<BoardNode> currentNodes, GameBoard gameBoard) {
        ArrayList<BoardNode> lastValidPosition = new ArrayList<BoardNode>(currentNodes);
        int offset = 1;

        while (true) {
            ArrayList<BoardNode> testNodes = new ArrayList<BoardNode>();
            Vector2 downDirection = new Vector2(0, offset);

            // Try to get all nodes at offset distance down
            for (BoardNode node : currentNodes) {
                Vector2 testPosition = node.getPosition().add(downDirection);
                BoardNode lookAtNode = gameBoard.getNode(testPosition);

                // Hit boundary or occupied node (that isn't part of current piece)
                if (lookAtNode == null ||
                    (!doesContainNode(currentNodes, lookAtNode) && lookAtNode.isOccupied())) {
                    return lastValidPosition;
                }
                testNodes.add(lookAtNode);
            }

            lastValidPosition = testNodes;
            offset++;
        }
    }

    private void occupyShadowNodes() {
        for (BoardNode node : this.shadowNodes) {
            if (!node.isOccupied() || node.isShadow()) {
                node.occupy(this.shape, true);
            }
        }
    }

    private void clearNodes() {
        for (BoardNode node : this.shadowNodes) {
            if (node.isShadow()) {
                node.occupy(null, false);
            }
        }
        this.shadowNodes.clear();
    }

    private boolean doesContainNode(ArrayList<BoardNode> nodes, BoardNode checkNode) {
        for (BoardNode node : nodes) {
            if (node.equals(checkNode)) {
                return true;
            }
        }
        return false;
    }

    public void destroy() {
        clearNodes();
    }
}
