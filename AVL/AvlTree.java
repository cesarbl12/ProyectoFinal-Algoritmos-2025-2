package AVL;
import java.util.ArrayList;
import java.util.List;

public class AvlTree {

    private static class Node {
        Product value;
        Node left;
        Node right;
        int height;

        Node(Product value) {
            this.value = value;
            this.height = 1; // hoja
        }
    }

    private Node root;

    //inserccion en el avl
    public void insert(Product p) {
        root = insert(root, p);
    }

    private Node insert(Node node, Product p) {
        if (node == null) {
            return new Node(p);
        }

        int key = p.getId();
        int nodeKey = node.value.getId();

        if (key < nodeKey) {
            node.left = insert(node.left, p);
        } else if (key > nodeKey) {
            node.right = insert(node.right, p);
        } else {
            // ID repetido
            node.value = p;
            return node;
        }

        updateHeight(node);
        return balance(node);
    }

    //busqueda por id
    public Product find(int id) {
        Node current = root;
        while (current != null) {
            int nodeKey = current.value.getId();
            if (id == nodeKey) return current.value;
            if (id < nodeKey)  current = current.left;
            else               current = current.right;
        }
        return null;
    }

    //recorridos
    public List<Product> inOrder() {
        List<Product> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(Node node, List<Product> out) {
        if (node == null) return;
        inOrder(node.left, out);
        out.add(node.value);
        inOrder(node.right, out);
    }

    public List<Product> preOrder() {
        List<Product> result = new ArrayList<>();
        preOrder(root, result);
        return result;
    }

    private void preOrder(Node node, List<Product> out) {
        if (node == null) return;
        out.add(node.value);
        preOrder(node.left, out);
        preOrder(node.right, out);
    }

    public List<Product> postOrder() {
        List<Product> result = new ArrayList<>();
        postOrder(root, result);
        return result;
    }

    private void postOrder(Node node, List<Product> out) {
        if (node == null) return;
        postOrder(node.left, out);
        postOrder(node.right, out);
        out.add(node.value);
    }


    private int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    private void updateHeight(Node n) {
        n.height = 1 + Math.max(height(n.left), height(n.right));
    }

    private int balanceFactor(Node n) {
        return height(n.left) - height(n.right);
    }

    private Node balance(Node n) {
        int bf = balanceFactor(n);

        // Caso izquierda pesada
        if (bf > 1) {
            if (balanceFactor(n.left) < 0) {
                // Rotación doble: izquierda-derecha
                n.left = rotateLeft(n.left);
            }
            return rotateRight(n);
        }

        // Caso derecha pesada
        if (bf < -1) {
            if (balanceFactor(n.right) > 0) {
                // Rotación doble: derecha-izquierda
                n.right = rotateRight(n.right);
            }
            return rotateLeft(n);
        }

        //ya esta balanceado
        return n;
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // Rotar
        x.right = y;
        y.left = T2;

        // Actualizar alturas
        updateHeight(y);
        updateHeight(x);

        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // Rotar
        y.left = x;
        x.right = T2;

        // Actualizar alturas
        updateHeight(x);
        updateHeight(y);

        return y;
    }
}
