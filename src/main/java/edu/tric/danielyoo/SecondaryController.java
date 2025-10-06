package edu.tric.danielyoo;

import java.net.URL;
import java.util.ResourceBundle;

import edu.tric.danielyoo.Graphics.Board;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

public class SecondaryController implements Initializable {
    @FXML
    private VBox root;  // Add this field
    private Board board = new Board();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        root.getChildren().add(board.getCanvas());
        App.getScene().setOnKeyPressed(this::handleKeyPress);
    }

    private void handleKeyPress(KeyEvent e){
        switch (e.getCode()) {
            case LEFT:
                System.out.println("MOVING LEFT");
                break;
            default:
                System.out.println("UNDEFINED");
        }
    }

    public void cleanup(){
        App.getScene().setOnKeyPressed(null); 
    }
}