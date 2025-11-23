package com.example.graphexplorer.AVL;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;

import java.util.List;

public class AvlView extends BorderPane {

    private final AvlCanvas canvas;
    private final Label titleLabel;

    public AvlView() {
        this.canvas = new AvlCanvas(600, 400);
        this.titleLabel = new Label("Visualización árbol AVL (ID_Producto)");
        titleLabel.setFont(Font.font(16));

        setPadding(new Insets(10));

        StackPane centerPane = new StackPane(canvas);
        centerPane.setPadding(new Insets(10));

        setTop(titleLabel);
        setCenter(centerPane);
    }

    public void setTree(AvlTree tree) {
        canvas.setTree(tree);
    }

    public void highlightPath(List<Producto> path) {
        canvas.highlightPath(path);
    }

    public void clearHighlight() {
        canvas.highlightPath(null);
    }

    public AvlCanvas getCanvas() {
        return canvas;
    }
}
