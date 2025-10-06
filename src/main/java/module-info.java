module edu.tric.danielyoo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens edu.tric.danielyoo to javafx.fxml;
    exports edu.tric.danielyoo;
}
