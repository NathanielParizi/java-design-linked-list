public final class MyLinkedList {
    private static final class Node {
        final int value;
        Node previous;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private final Node head = new Node(0);
    private final Node tail = new Node(0);
    private int size;

    public MyLinkedList() {
        head.next = tail;
        tail.previous = head;
    }

    public int get(int index) {
        if (index < 0 || index >= size) return -1;
        return nodeAt(index).value;
    }

    public void addAtHead(int value) {
        insertBefore(head.next, value);
    }

    public void addAtTail(int value) {
        insertBefore(tail, value);
    }

    public void addAtIndex(int index, int value) {
        if (index < 0 || index > size) return;
        insertBefore(index == size ? tail : nodeAt(index), value);
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) return;
        Node node = nodeAt(index);
        node.previous.next = node.next;
        node.next.previous = node.previous;
        size--;
    }

    private void insertBefore(Node successor, int value) {
        Node node = new Node(value);
        node.previous = successor.previous;
        node.next = successor;
        node.previous.next = node;
        successor.previous = node;
        size++;
    }

    private Node nodeAt(int index) {
        if (index < size / 2) {
            Node node = head.next;
            for (int i = 0; i < index; i++) node = node.next;
            return node;
        }
        Node node = tail.previous;
        for (int i = size - 1; i > index; i--) node = node.previous;
        return node;
    }

    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();
        list.addAtHead(10);
        list.addAtTail(30);
        list.addAtIndex(1, 20);
        System.out.println(list.get(1));
        list.deleteAtIndex(1);
        System.out.println(list.get(1));
    }
}
