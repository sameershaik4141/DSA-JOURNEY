
import java.util.Scanner;

class BinarySearchTree {

    private Node root;

    class Node {

        int value;
        Node left;
        Node right;
        private int height;

        public Node(int value) {
            this.value = value;
        }

        public int getValue(Node node) {
            return node.value;
        }
    }

    public BinarySearchTree() {

    }

    public int height(Node node) {
        if (node == null) {
            return -1;
        }
        return node.height;
    }

    public void populate(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            insert(arr[i]);
        }
    }

    public void insert(int val) {
        root = insert(this.root, val);
    }

    public Node insert(Node node, int val) {
        if (node == null) {
            node = new Node(val);
            return node;
        }
        if (val < node.value) {
            node.left = insert(node.left, val);
        }
        if (val > node.value) {
            node.right = insert(node.right, val);
        }
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }

    public void display() {
        display(this.root, "root node is");
    }

    private void display(Node node, String details) {
        if (node == null) {
            return;
        }
        System.out.println(details + " :" + node.value);
        display(node.left, "the left of" + node.value);
        display(node.right, "the right of" + node.value);
    }

    public void preorder() {
        preorder(this.root);
    }

    private void preorder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.value + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public void postorder() {
        postorder(this.root);
    }

    private void postorder(Node node) {
        if (node == null) {
            return;
        }
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.value + " ");
    }
}
