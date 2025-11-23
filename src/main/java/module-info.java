module com.example.graphexplorer {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;

    opens com.example.graphexplorer.AVL to javafx.fxml;
    exports com.example.graphexplorer.AVL;
}
