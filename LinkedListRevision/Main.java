
class LL {

    private Node head;
    private Node tail;
    private int size;

    public LL() {
        this.size = 0;
    }

    class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public void insertBegin(int data) {
        Node node = new Node(data);
        if (tail == null) {
            tail = node;
        }
        node.next = head;
        head = node;
        size++;
    }

    public void reverse() {
        Node prev = null;
        Node cur = head;
        while (cur != null) {
            Node front = cur.next;
            cur.next = prev;
            prev = cur;
            cur = front;
        }
        head = prev;
    }

    public void insert(int data, int idx) {
        Node node = new Node(data);
        Node temp = findNode(idx);
        node.next = temp.next;
        temp.next = node;
        size++;
    }

    public Node findNode(int n) {
        Node temp = head;

        while (n > 0) {
            temp = temp.next;
            n--;
        }
        return temp;
    }

    public void insertEnd(int data) {
        Node node = new Node(data);
        if (head == null) {
            insertBegin(data);
            size++;
            return;
        }
        tail.next = node;
        tail = node;
        size++;
    }

    public void show() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

public class Main {

    public static void main(String[] args) {
        LL list = new LL();
        list.insertEnd(1);
        list.insertEnd(2);
        list.insertEnd(3);
        list.insertEnd(4);
        list.insertEnd(5);
        list.insert(21, 2);
        list.show();
        list.reverse();
        list.show();
    }
}
