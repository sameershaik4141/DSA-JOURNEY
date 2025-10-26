
import java.util.Scanner;

class BinaryTree {

    public BinaryTree() {

    }

    private class Node {

        int value;
        Node left;
        Node right;

        public Node(int val) {
            this.value = val;
        }
    }
    private Node root;

    public void populate(Scanner sc) {
        System.out.println("Enter the value of the root node");
        int val = sc.nextInt();
        this.root = new Node(val);
        populate(sc, this.root);
    }

    private void populate(Scanner sc, Node node) {
        System.out.println("Do you want to enter on left side" + node.value);
        boolean left = sc.nextBoolean();
        if (left) {
            System.out.println("Enter the value to insert on left" + node.value);
            int val = sc.nextInt();
            node.left = new Node(val);
            populate(sc, node.left);
        }
        System.out.println("Do you want to enter on right side" + node.value);
        boolean right = sc.nextBoolean();
        if (right) {
            System.out.println("Enter the value to insert on right" + node.value);
            int val = sc.nextInt();
            node.right = new Node(val);
            populate(sc, node.right);
        }
    }

    public void display() {
        display(root, 0);
    }

    private void display(Node node, int level) {
        if (node == null) {
            return;
        }
        display(node.right, level + 1);
        if (level != 0) {
            for (int i = 0; i < level - 1; i++) {
                System.out.print("|\t\t");
            }
            System.out.println("|--->" + node.value);
        } else {
            System.out.println(node.value);
        }
        display(node.left, level + 1);
    }
}

public class Main {

    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        bt.populate(new Scanner(System.in));
        bt.display();
    }
}
