
class DLL {

    private Node head;

    private int size;

    class Node {

        private int value;
        private Node next;
        private Node prev;

        public Node(int value) {
            this.value = value;
        }
    }

    public void insertFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if (head != null) {
            head.prev = node;
        }
        head = node;
        size++;
    }

    public void insertLast(int val) {
        if (head == null) {
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        Node lastNode = findLastNode(head, size);
        lastNode.next = node;
        node.prev = lastNode;
        node.next = null;
        size++;
    }

    public Node findLastNode(Node temp, int n) {
        int i = 1;
        while (i < n) {
            temp = temp.next;
            i++;
        }
        return temp;
    }

    public void insert(int value, int val) {
        Node node = findNode(value);
        if (node == null) {
            return;
        }
        Node newNode = new Node(val);
        newNode.next = node.next;
        node.next = newNode;
        newNode.prev = node;
        if (newNode.next != null) {
            node.next.prev = newNode;
        } else {
            newNode.next = null;
        }
    }

    public Node findNode(int value) {
        Node temp = head;
        while (temp != null) {
            if (temp.value == value) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    public void display() {
        Node temp = head;
        Node node = null;
        while (temp != null) {
            System.out.print(temp.value + "-->");
            node = temp;
            temp = temp.next;
        }
        System.out.println("null");
        while (node != null) {
            System.out.print(node.value + "<--");
            node = node.prev;
        }
        System.out.println("start");
    }

}

public class Mainfunction {

    public static void main(String args[]) {
        DLL list = new DLL();
        list.insertFirst(1);
        list.insertLast(2);
        list.insertLast(3);
        list.insertLast(4);
        list.insertLast(5);
        list.insertLast(6);
        list.insert(6, 15);

        list.display();
    }
}
