public class PathList {
    private static class Node {
        int position;
        Node next;
        Node(int position) { this.position = position; }
    }
    private Node head, tail;

    public void add(int position) {
        Node node = new Node(position);
        if (head == null) head = node;
        else tail.next = node;
        tail = node;
    }

    public void removeLast() {
        if (head == null) return;
        if (head == tail) { head = tail = null; return; }
        Node current = head;
        while (current.next != tail) current = current.next;
        current.next = null;
        tail = current;
    }

    public void display() {
        System.out.print("Linked-list path: ");
        for (Node n = head; n != null; n = n.next)
            System.out.print(n.position + (n.next == null ? "" : " -> "));
        System.out.println(head == null ? "(empty)" : " -> NULL");
    }
}
