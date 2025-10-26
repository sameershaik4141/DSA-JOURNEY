
import java.util.Scanner;

 class BinaryTree {

    public BinaryTree() {

    }

    private class Node {

        int value;
        Node left;
        Node right;

        public Node(int val) {
            this.value = value;
        }
    }
    private Node root;

    public void populate(Scanner sc) {
        System.out.println("Enter the value of the root node");
        int val = sc.nextInt();
        root = new Node(val);
        populate(sc, this.root);
    }

    private void populate(Scanner sc, Node node) {
        System.out.println("Do you want to enter on left side");
        boolean left = sc.nextBoolean();
        if (left) {
            System.out.println("Enter the value to insert on left");
            int val = sc.nextInt();
            Node newNode = new Node(val);
            populate(sc, node.left);
        }
        System.out.println("Do you want to enter on right side");
        boolean right = sc.nextBoolean();
        if (right) {
            System.out.println("Enter the value to insert on right");
            int val = sc.nextInt();
            Node newNode = new Node(val);
            populate(sc, node.right);
        }
    }
    public void display(){

    }
}
public class Main{
    psv
}
