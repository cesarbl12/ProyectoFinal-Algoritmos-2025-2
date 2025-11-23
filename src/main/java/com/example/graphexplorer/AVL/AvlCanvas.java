package com.example.graphexplorer.AVL;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AvlCanvas extends Canvas {

    private AvlTree tree;

    private static final double NODE_RADIUS  = 20;
    private static final double VERTICAL_GAP = 70;
    private static final double MIN_H_GAP    = 25;

    private final Set<Integer> highlightedIds = new HashSet<>();

    public AvlCanvas(double width, double height) {
        super(width, height);

        widthProperty().addListener((obs, oldV, newV) -> redraw());
        heightProperty().addListener((obs, oldV, newV) -> redraw());
    }

    public void setTree(AvlTree tree) {
        this.tree = tree;
        redraw();
    }

    public void highlightPath(List<Producto> path) {
        highlightedIds.clear();
        if (path != null) {
            for (Producto p : path) {
                highlightedIds.add(p.getIdProducto());
            }
        }
        redraw();
    }

    public void redraw() {
        GraphicsContext gc = getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, getWidth(), getHeight());

        if (tree == null || tree.getRoot() == null) {
            gc.setFill(Color.GRAY);
            gc.setFont(Font.font(14));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("No hay datos en el AVL", getWidth() / 2, getHeight() / 2);
            return;
        }

        double rootX = getWidth() / 2;
        double rootY = 40;
        double initialGap = Math.max(getWidth() / 4, 80);

        drawNode(gc, tree.getRoot(), rootX, rootY, initialGap);
    }

    private void drawNode(GraphicsContext gc, AvlNode node,
                          double x, double y, double hGap) {
        if (node == null) return;

        double childY  = y + VERTICAL_GAP;
        double nextGap = Math.max(hGap / 2, MIN_H_GAP);


        // Hijo izquierdo
        if (node.left != null) {
            double leftX = x - hGap;

            boolean parentHighlighted = isHighlighted(node);
            boolean leftHighlighted   = isHighlighted(node.left);

            gc.setStroke((parentHighlighted && leftHighlighted) ? Color.ORANGE : Color.GRAY);
            gc.strokeLine(x, y, leftX, childY);

            drawNode(gc, node.left, leftX, childY, nextGap);
        }

        // Hijo derecho
        if (node.right != null) {
            double rightX = x + hGap;

            boolean parentHighlighted = isHighlighted(node);
            boolean rightHighlighted  = isHighlighted(node.right);

            gc.setStroke((parentHighlighted && rightHighlighted) ? Color.ORANGE : Color.GRAY);
            gc.strokeLine(x, y, rightX, childY);

            drawNode(gc, node.right, rightX, childY, nextGap);
        }

        boolean highlighted = isHighlighted(node);

        Color fillColor   = highlighted ? Color.ORANGE : Color.BEIGE;
        Color borderColor = highlighted ? Color.RED    : Color.BLACK;
        Color textColor   = highlighted ? Color.BLACK  : Color.BLACK;

        gc.setFill(fillColor);
        gc.fillOval(x - NODE_RADIUS, y - NODE_RADIUS,
                NODE_RADIUS * 2, NODE_RADIUS * 2);

        gc.setStroke(borderColor);
        gc.strokeOval(x - NODE_RADIUS, y - NODE_RADIUS,
                NODE_RADIUS * 2, NODE_RADIUS * 2);

        gc.setFill(textColor);
        gc.setFont(Font.font(12));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(String.valueOf(node.data.getIdProducto()), x, y + 4);
    }

    private boolean isHighlighted(AvlNode node) {
        if (node == null || node.data == null) return false;
        return highlightedIds.contains(node.data.getIdProducto());
    }
}
