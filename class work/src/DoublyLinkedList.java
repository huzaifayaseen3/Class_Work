class DoublyNode {
    int data;
    DoublyNode prev, next;
    DoublyNode(int data) { this.data = data; }
}

public class DoublyLinkedList {
    DoublyNode head;

    void add(int data) {
        DoublyNode newNode = new DoublyNode(data);
        if(head == null) { head = newNode; return; }
        DoublyNode temp = head;
        while(temp.next != null) temp = temp.next;
        temp.next = newNode;
        newNode.prev = temp;
    }

    void display() {
        DoublyNode temp = head;
        while(temp != null) {
            System.out.print(temp.data + " ↔ ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
