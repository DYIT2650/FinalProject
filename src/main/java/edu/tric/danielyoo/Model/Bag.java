package edu.tric.danielyoo.Model;

import edu.tric.danielyoo.Shared.Shape;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

//in modern Tetris, a "Bag" is used to have a controlled randomness element. As there are 7 types of pieces in tetris, you would start off with
//all 7 pieces in the bag, and when a new piece is generated, you grab it from the current bag. once we run out of pieces, we add onto the bag again
//new pieces. we want to have at least 7 pieces in the bag, but technically can do with just 1 piece left just so long as we can peek into the bag.
//peeking will be implemented to show the next upcoming piece
public class Bag {
    private ObservableList<Shape> currentPieces;
    private ObjectProperty<Shape> heldPieceShape;
    private boolean isSwappable;

    public Bag() {
        this.currentPieces = FXCollections.observableArrayList();
        this.heldPieceShape = new SimpleObjectProperty<>(null);
        this.isSwappable = true;
        addAnotherBag();
    }

    private void addAnotherBag() {
        List<Shape> tempBag = new ArrayList<>(Arrays.asList(Shape.values()));
        Collections.shuffle(tempBag);
        this.currentPieces.addAll(tempBag);
    }

    public Shape peekSwapPiece() {
        return this.heldPieceShape.get();
    }

    public Shape replaceSwapPiece(Shape newPieceShape) {
        if (!this.isSwappable) return null;
        Shape originalBagPiece = this.heldPieceShape.get();
        this.heldPieceShape.set(newPieceShape);
        this.isSwappable = false;
        return originalBagPiece;
    }

    public void resetSwappable() {
        this.isSwappable = true;
    }

    public boolean canSwap() {
        return this.isSwappable;
    }

    public Shape getNextPiece() {
        if (this.currentPieces.size() < 7) {
            addAnotherBag();
        }
        return this.currentPieces.remove(0);
    }

    public ObservableList<Shape> getAllPieces() {
        return this.currentPieces;
    }

    public ObservableList<Shape> currentPiecesProperty() {
        return this.currentPieces;
    }

    public ObjectProperty<Shape> heldPieceProperty() {
        return this.heldPieceShape;
    }

    public void reset() {
        this.currentPieces.clear();
        this.heldPieceShape.set(null);
        this.isSwappable = true;
        addAnotherBag();
    }
}
