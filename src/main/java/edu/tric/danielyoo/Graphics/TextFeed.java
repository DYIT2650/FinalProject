package edu.tric.danielyoo.Graphics;

import edu.tric.danielyoo.Model.TetrisGame;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class TextFeed {
    private Label label;

    public TextFeed() {
        this.label = new Label("");
        this.label.setFont(Font.font("Arial", FontWeight.LIGHT, 14));
        this.label.setOpacity(0);
    }

    public void bindToGame(TetrisGame game) {
        game.actionNotificationProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && !newVal.isEmpty()) {
                this.label.setText(newVal);
                this.label.setOpacity(1);

                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                FadeTransition fade = new FadeTransition(Duration.seconds(0.5), this.label);
                fade.setFromValue(1);
                fade.setToValue(0);

                SequentialTransition sequence = new SequentialTransition(pause, fade);
                sequence.play();
            }
        });
    }

    public Label getLabel() {
        return this.label;
    }
}
