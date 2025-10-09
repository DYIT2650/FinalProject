package edu.tric.danielyoo.Graphics;

import edu.tric.danielyoo.Model.TetrisGame;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class GameStatsPanel {
    private VBox panel;
    private Label scoreLabel;
    private Label levelLabel;
    private Label linesLabel;

    public GameStatsPanel() {
        this.scoreLabel = new Label("Score: 0");
        this.levelLabel = new Label("Level: 1");
        this.linesLabel = new Label("Lines: 0");

        this.scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        this.levelLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        this.linesLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        this.panel = new VBox(10);
        this.panel.setPadding(new Insets(10));
        this.panel.setPrefWidth(150);
        this.panel.setMinWidth(150);
        this.panel.getChildren().addAll(this.scoreLabel, this.levelLabel, this.linesLabel);
    }

    public void bindToGame(TetrisGame game) {
        this.scoreLabel.textProperty().bind(
            Bindings.concat("Score: ", game.scoreProperty().asString())
        );
        this.levelLabel.textProperty().bind(
            Bindings.concat("Level: ", game.levelProperty().asString())
        );
        this.linesLabel.textProperty().bind(
            Bindings.concat("Lines: ", game.linesClearedProperty().asString())
        );
    }

    public VBox getPanel() {
        return this.panel;
    }
}
