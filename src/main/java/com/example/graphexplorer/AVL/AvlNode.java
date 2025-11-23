package com.example.graphexplorer.AVL;

public class AvlNode {

    Producto data;
    AvlNode left;
    AvlNode right;
    int height;

    public AvlNode(Producto data) {
        this.data = data;
        this.height = 1; // altura de un nodo hoja
    }
}
