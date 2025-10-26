
import java.util.List;

class LL {

    private Node head;
    private Node tail;
    private int size;

    class Node {

        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.next = next;
            this.value = value;
        }
    }

    public LL() {
        this.size = 0;
    }

    public void insertFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = head;
        }
        size++;
    }

    public void insertLast(int value) {
        Node node = new Node(value);
        if (tail == null) {
            head = node;
            tail = node;
        }
        tail.next = node;
        tail = node;
        size++;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + "-->");
            temp = temp.next;
        }
        System.out.println("Null");
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void particularIndex(int idx, int value) {
        if (isEmpty()) {
            insertLast(value);
            return;
        }
        Node temp = head;
        int i = 1;
        while (i < idx) {
            temp = temp.next;
            i++;
        }
        Node node = new Node(value);
        Node newtemp = temp.next;
        temp.next = node;
        node.next = newtemp;
    }

    public int deleteFirst() {
        int val = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return val;
    }

    public int deleteparticular(int idx) {
        Node temp = head;
        int i = 1;
        while (i < idx) {
            temp = temp.next;
            i++;
        }
        int val = temp.next.value;
        temp.next = temp.next.next;
        size--;
        return val;
    }

    public int deleteLast() {
        Node temp = head;
        int i = 1;
        while (i < size) {
            temp = temp.next;
            i++;
        }
        int val = tail.value;
        tail = temp;
        tail.next = null;
        return val;
    }
}

public class Main {

    public static void main(String[] args) {
        LL list = new LL();
        list.insertLast(3);
        list.insertLast(5);
        list.insertLast(9);
        list.insertLast(8);
        list.insertLast(12);
        list.insertLast(18);
        list.particularIndex(3, 1);
        //list.deleteFirst();
        list.deleteparticular(3);
        list.deleteLast();
        list.display();
        //System.out.print(list.isEmpty());

    }
}
