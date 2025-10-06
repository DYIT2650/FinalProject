package edu.tric.danielyoo;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.Initializable;

public class SecondaryController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        runGame();
    }

    private void runGame() {
        System.out.println("Game started!");
    }
}