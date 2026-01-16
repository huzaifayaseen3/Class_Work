
class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; }
}

public class SinglyLinkedList {
    Node head;

    void add(int data) {
        Node newNode = new Node(data);
        if(head == null) { head = newNode; return; }
        Node temp = head;
        while(temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    void removeFirst() {
        if(head != null) head = head.next;
    }

    void removeLast() {
        if(head == null) return;
        if(head.next == null) { head = null; return; }
        Node temp = head;
        while(temp.next.next != null) temp = temp.next;
        temp.next = null;
    }

    void display() {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.add(10); list.add(20); list.add(30);
        list.display();  // 10 → 20 → 30 → null

        list.removeFirst();
        list.display();  // 20 → 30 → null

        list.removeLast();
        list.display();  // 20 → null
    }
}
