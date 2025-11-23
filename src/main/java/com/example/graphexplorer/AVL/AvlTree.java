package com.example.graphexplorer.AVL;

import java.util.ArrayList;
import java.util.List;


public class AvlTree {

    private AvlNode root;

    public void clear() {
        root = null;
    }

    public void insert(Producto producto) {
        root = insert(root, producto);
    }

    private AvlNode insert(AvlNode node, Producto producto) {
        if (node == null) {
            return new AvlNode(producto);
        }

        int key = producto.getIdProducto();
        int nodeKey = node.data.getIdProducto();

        if (key < nodeKey) {
            node.left = insert(node.left, producto);
        } else if (key > nodeKey) {
            node.right = insert(node.right, producto);
        } else {
            //no insertamos id repetidos
            return node;
        }

        updateHeight(node);
        return balance(node);
    }


    private int getHeight(AvlNode node) {
        return (node == null) ? 0 : node.height;
    }

    private void updateHeight(AvlNode node) {
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }

    private int getBalance(AvlNode node) {
        return (node == null) ? 0 : getHeight(node.left) - getHeight(node.right);
    }

    public List<Producto> pathToId(int idBuscado) {
        List<Producto> path = new ArrayList<>();
        AvlNode current = root;

        while (current != null) {
            Producto p = current.data;
            path.add(p);

            int nodeId = p.getIdProducto();

            if (idBuscado == nodeId) {
                break;
            } else if (idBuscado < nodeId) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return path;
    }


    private AvlNode rotateRight(AvlNode y) {
        AvlNode x = y.left;
        AvlNode T2 = x.right;

        x.right = y;
        y.left = T2;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    private AvlNode rotateLeft(AvlNode x) {
        AvlNode y = x.right;
        AvlNode T2 = y.left;

        y.left = x;
        x.right = T2;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    private AvlNode balance(AvlNode node) {
        int balance = getBalance(node);

        // Caso Izq-Izq
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rotateRight(node);
        }

        // Caso Izq-Der
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Caso Der-Der
        if (balance < -1 && getBalance(node.right) <= 0) {
            return rotateLeft(node);
        }

        // Caso Der-Izq
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }


    public List<Producto> inOrder() {
        List<Producto> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(AvlNode node, List<Producto> result) {
        if (node == null) return;
        inOrder(node.left, result);
        result.add(node.data);
        inOrder(node.right, result);
    }

    public List<Producto> preOrder() {
        List<Producto> result = new ArrayList<>();
        preOrder(root, result);
        return result;
    }

    private void preOrder(AvlNode node, List<Producto> result) {
        if (node == null) return;
        result.add(node.data);
        preOrder(node.left, result);
        preOrder(node.right, result);
    }

    public List<Producto> postOrder() {
        List<Producto> result = new ArrayList<>();
        postOrder(root, result);
        return result;
    }

    private void postOrder(AvlNode node, List<Producto> result) {
        if (node == null) return;
        postOrder(node.left, result);
        postOrder(node.right, result);
        result.add(node.data);
    }


    public Producto findById(int productId) {
        AvlNode node = findNode(root, productId);
        return (node != null) ? node.data : null;
    }

    public boolean containsId(int productId) {
        return findNode(root, productId) != null;
    }

    private AvlNode findNode(AvlNode node, int productId) {
        if (node == null) {
            return null;
        }

        int currentId = node.data.getIdProducto();

        if (productId == currentId) {
            return node;
        } else if (productId < currentId) {
            return findNode(node.left, productId);
        } else {
            return findNode(node.right, productId);
        }
    }


    public AvlNode getRoot() {
        return root;
    }
}

