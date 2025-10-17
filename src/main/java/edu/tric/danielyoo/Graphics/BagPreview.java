package edu.tric.danielyoo.Graphics;

import edu.tric.danielyoo.Model.TetrisGame;
import edu.tric.danielyoo.Shared.Shape;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.layout.VBox;

public class BagPreview {
    private VBox panel;
    private PreviewFrame[] previewFrames;
    private static final int PREVIEW_COUNT = 4;

    //consolidates multiple preview frames to show a visual of what's in the bag
    public BagPreview() {
        this.panel = new VBox(10);
        this.panel.setPadding(new Insets(10));

        this.previewFrames = new PreviewFrame[PREVIEW_COUNT];
        for (int i = 0; i < PREVIEW_COUNT; i++) {
            this.previewFrames[i] = new PreviewFrame();
            this.panel.getChildren().add(this.previewFrames[i].getCanvas());
        }
    }

    public void bindToGame(TetrisGame game) {
        ObservableList<Shape> pieces = game.getBag().currentPiecesProperty();

        updatePreviews(pieces);
        //because we do this "manually" aka not binding the preview frames themselves, we'll need to update them with a separate method 
        pieces.addListener((ListChangeListener<Shape>) change -> {
            updatePreviews(pieces);
        });
    }

    //feels a little ugly, maybe we could've somehow made the observablelist a list of object properties? but this is simplest and works too 
    private void updatePreviews(ObservableList<Shape> pieces) {
        for (int i = 0; i < PREVIEW_COUNT; i++) {
            if (i < pieces.size()) {
                this.previewFrames[i].update(pieces.get(i));
            } else {
                this.previewFrames[i].update(null);
            }
        }
    }

    public VBox getPanel() {
        return this.panel;
    }
}